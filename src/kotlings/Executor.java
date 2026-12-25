package kotlings;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jetbrains.kotlin.cli.jvm.K2JVMCompiler;

/**
 * Compila um exercício e o roda em outro processo, para que nada nele derrube o kotlings.
 *
 * O compilador do Kotlin fica carregado aqui dentro: chamar o comando kotlinc a cada vez levaria
 * uns 4 segundos, quase todos gastos em abrir o próprio compilador.
 */
final class Executor {
    private static final int LIMITE_SEGUNDOS = 10;
    private static final int LIMITE_CARACTERES = 50_000;

    /** Ex.: "/tmp/x/Ex006_Val.kt:4:9: error: [VAL_REASSIGNMENT] 'val' cannot be reassigned." */
    private static final Pattern ERRO = Pattern.compile("^.*\\.kt:(\\d+):(\\d+): error: (?:\\[(\\w+)] )?(.*)$");
    private static final Pattern OUTRA_MENSAGEM = Pattern.compile("^(?:.*\\.kt:\\d+:\\d+: )?(?:warning|info|error): .*$");

    /** Erros que quase sempre somem quando os outros são consertados. */
    private static final Set<String> CONSEQUENCIAS = Set.of("CANNOT_INFER_PARAMETER_TYPE", "NO_ELSE_IN_WHEN");
    /** No mesmo ponto do código, estes dizem menos do que os outros. */
    private static final Set<String> GENERICOS =
            Set.of("UNRESOLVED_REFERENCE", "ARGUMENT_TYPE_MISMATCH", "CONDITION_TYPE_MISMATCH");

    private final Path lib;
    private final Path temporario;
    private final String bibliotecas;
    private Path teste;

    Executor(Path raiz, Path kotlin) throws IOException {
        lib = raiz.resolve("lib");
        // As corrotinas vêm junto com o compilador, então não é preciso baixar nada.
        bibliotecas = kotlin.resolve("lib/kotlin-stdlib.jar") + File.pathSeparator
                + kotlin.resolve("lib/kotlinx-coroutines-core-jvm.jar");
        temporario = Files.createTempDirectory("kotlings-");
        // No encerramento, e não em um close(), para limpar também depois de um Ctrl+C.
        Runtime.getRuntime().addShutdownHook(new Thread(this::apagarTemporarios));
    }

    Resultado avaliar(Exercicio exercicio, Path fonte) throws IOException, InterruptedException {
        String classpath = bibliotecas + File.pathSeparator + classesDeTeste();
        Path classes = Files.createTempDirectory(temporario, exercicio.nome());
        List<Resultado.Erro> erros = compilar(fonte, classes, classpath);
        return erros.isEmpty()
                ? rodar(exercicio, classes + File.pathSeparator + classpath)
                : new Resultado.NaoCompila(erros);
    }

    /** O lib/Teste.kt é compilado uma vez só, no primeiro exercício. */
    private synchronized Path classesDeTeste() throws IOException {
        if (teste == null) {
            Path classes = Files.createTempDirectory(temporario, "teste");
            var erros = compilar(lib.resolve("Teste.kt"), classes, bibliotecas);
            if (!erros.isEmpty()) throw new IOException("O lib/Teste.kt não compila: " + erros);
            teste = classes;
        }
        return teste;
    }

    private static List<Resultado.Erro> compilar(Path fonte, Path classes, String classpath) throws IOException {
        var buffer = new ByteArrayOutputStream();
        var saida = new PrintStream(buffer, true, StandardCharsets.UTF_8);
        var fim = new K2JVMCompiler().exec(saida, "-d", classes.toString(), "-cp", classpath,
                "-no-stdlib", "-no-reflect", "-nowarn", "-Xrender-internal-diagnostic-names", fonte.toString());
        String texto = buffer.toString(StandardCharsets.UTF_8);
        List<Resultado.Erro> erros = lerErros(texto, Files.readAllLines(fonte));
        if (erros.isEmpty() && fim.getCode() != 0) throw new IOException("O compilador do Kotlin falhou:\n" + texto);
        return erros;
    }

    /** Cada erro é uma ou mais linhas de mensagem, a linha do código e uma linha só com um ^. */
    private static List<Resultado.Erro> lerErros(String texto, List<String> fonte) {
        var erros = new ArrayList<Resultado.Erro>();
        boolean naMensagem = false;
        for (String linha : texto.lines().toList()) {
            Matcher m = ERRO.matcher(linha);
            if (m.matches()) {
                int numero = Integer.parseInt(m.group(1));
                String trecho = numero <= fonte.size() ? fonte.get(numero - 1) : "";
                String codigo = m.group(3) == null ? "" : m.group(3);
                erros.add(new Resultado.Erro(codigo, m.group(4), numero, Integer.parseInt(m.group(2)), trecho));
                naMensagem = true;
            } else if (OUTRA_MENSAGEM.matcher(linha).matches()) {
                naMensagem = false;
            } else if (naMensagem) {
                var ultimo = erros.getLast();
                naMensagem = !linha.equals(ultimo.trecho());
                if (naMensagem) erros.set(erros.size() - 1, ultimo.comMais(linha));
            }
        }
        return organizar(erros);
    }

    /**
     * O que mais importa vem primeiro. O compilador trabalha em etapas e não segue a ordem do arquivo,
     * e um engano só costuma provocar vários erros.
     */
    private static List<Resultado.Erro> organizar(List<Resultado.Erro> erros) {
        var ordem = Comparator.<Resultado.Erro>comparingInt(e -> CONSEQUENCIAS.contains(e.codigo()) ? 1 : 0)
                .thenComparingLong(Resultado.Erro::linha)
                .thenComparingLong(Resultado.Erro::coluna)
                .thenComparingInt(e -> GENERICOS.contains(e.codigo()) ? 1 : 0);
        List<Resultado.Erro> escrita = erros.stream().filter(e -> e.codigo().equals("SYNTAX")).toList();
        if (escrita.isEmpty()) return erros.stream().sorted(ordem).toList();

        // Com um erro de escrita, os outros são o compilador tentando adivinhar. E um por linha basta.
        var linhas = new HashSet<Long>();
        return escrita.stream()
                .sorted(Comparator.comparing((Resultado.Erro e) -> !e.mensagem().contains("Unclosed comment"))
                        .thenComparing(ordem))
                .filter(e -> linhas.add(e.linha()))
                .toList();
    }

    private Resultado rodar(Exercicio exercicio, String classpath) throws IOException, InterruptedException {
        String java = Path.of(System.getProperty("java.home"), "bin", "java").toString();
        var construtor = new ProcessBuilder(java, "-XX:TieredStopAtLevel=1", "-XX:+UseSerialGC", "-Xmx256m",
                "-XX:MaxJavaStackTraceDepth=50", // a pilha de um StackOverflowError passaria do limite de saída
                "-Dstdout.encoding=UTF-8", "-Dstderr.encoding=UTF-8",
                "-cp", classpath, exercicio.nome() + "Kt"); // a main de Ex001_X.kt fica na classe Ex001_XKt
        construtor.redirectErrorStream(true);
        construtor.environment().remove("JAVA_TOOL_OPTIONS");

        Process processo = construtor.start();
        processo.getOutputStream().close();

        var buffer = new StringBuffer();
        Thread leitor = Thread.ofVirtual().start(() -> lerSaida(processo, buffer));
        boolean terminou = processo.waitFor(LIMITE_SEGUNDOS, TimeUnit.SECONDS);
        if (!terminou) processo.destroyForcibly().waitFor();
        leitor.join();

        if (!terminou || buffer.length() > LIMITE_CARACTERES) {
            return new Resultado.NaoTerminou(buffer.toString());
        }
        String saida = normalizar(buffer.toString());
        if (processo.exitValue() != 0) {
            return new Resultado.Falhou(saida);
        }
        String esperada = exercicio.saidaEsperada().map(Executor::normalizar).orElse(saida);
        return saida.equals(esperada)
                ? new Resultado.Passou(saida)
                : new Resultado.SaidaDiferente(esperada, saida);
    }

    private static void lerSaida(Process processo, StringBuffer destino) {
        try (var leitor = processo.inputReader(StandardCharsets.UTF_8)) {
            var pedaco = new char[4096];
            int lidos;
            while ((lidos = leitor.read(pedaco)) > 0) {
                destino.append(pedaco, 0, lidos);
                if (destino.length() > LIMITE_CARACTERES) {
                    processo.destroyForcibly();
                    return;
                }
            }
        } catch (IOException e) {
            // O processo foi encerrado no meio da leitura; fica o que já foi lido.
        }
    }

    /** Ignora espaços no fim das linhas e linhas em branco no fim do texto. */
    private static String normalizar(String texto) {
        return String.join("\n", texto.lines().map(String::stripTrailing).toList()).stripTrailing();
    }

    private void apagarTemporarios() {
        try (var arquivos = Files.walk(temporario)) {
            for (Path p : arquivos.sorted(Comparator.reverseOrder()).toList()) Files.delete(p);
        } catch (IOException e) {
            // Sobrou lixo na pasta temporária do sistema, que ele mesmo limpa depois.
        }
    }
}
