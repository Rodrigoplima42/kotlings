package kotlings;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Pattern;

/** Explica em português, sem jargão, os erros mais comuns do compilador e as exceções mais comuns. */
final class Explicador {
    private Explicador() {}

    /** Os erros de escrita têm todos o mesmo código, SYNTAX. O que muda é a mensagem. */
    private static final Map<String, String> ESCRITA = new LinkedHashMap<>();

    private static final Map<String, String> COMPILADOR = new HashMap<>();

    private static final Map<String, String> EXCECOES = new LinkedHashMap<>();

    /** Ex.: "expected 'Int', actual 'Int?'" ou "actual type is 'Int?', but 'Int' was expected" */
    private static final Pattern SO_FALTOU_O_NULL = Pattern.compile(
            "expected '(.+)', actual '\\1\\?'|'(.+)\\?', but '\\2' was expected");
    private static final String PODE_SER_NULL = """
            O ? no fim do tipo mostra que esse valor pode ser null, e aqui só serve um que nunca seja.
            Dê um valor reserva com ?: ou trate o null antes.""";
    private static final String NAO_E_EXCECAO = """
            Só dá para lançar uma exceção, e isso não é uma. Uma classe vira exceção quando estende
            Exception.""";
    private static final String NAO_PROMETEU_NADA = """
            A função devolve um valor, mas não avisa isso no cabeçalho. Sem um tipo depois dos
            parênteses, o Kotlin entende que ela não devolve nada, o que se chama Unit.""";

    static {
        ESCRITA.put("Expecting '\"'", """
                Um texto entre aspas comuns precisa abrir e fechar na mesma linha. Falta uma aspa.""");
        ESCRITA.put("Unclosed comment", """
                Um comentário começou com /* e nunca terminou. Se há outro /* dentro dele, cada um
                precisa do seu próprio */.""");
        ESCRITA.put("Expecting a condition in parentheses", """
                A condição de um if ou de um while fica sempre entre parênteses.""");
        ESCRITA.put("Expecting 'in'", """
                Em um for, a palavra in separa o nome do que vai ser percorrido.""");
        ESCRITA.put("Expecting ')'", """
                Falta fechar um parêntese, ou há algo dentro dele que não deveria estar ali. Conte
                quantos abrem e quantos fecham na linha.""");
        ESCRITA.put("Expecting '}'", """
                Falta fechar uma chave. O Kotlin só percebe no fim do bloco ou do arquivo, então
                procure para cima: qual { ficou sem o seu }?""");
        ESCRITA.put("Expecting '->'", """
                Dentro de um when, cada caso é escrito como: valor -> o que fazer.""");
        ESCRITA.put("Expecting an expression", """
                Aqui precisava haver um valor ou uma conta, mas não há nada. Algo ficou pela metade.""");
        ESCRITA.put("Expecting a top level declaration", """
                Fora das funções e das classes só cabem declarações, que começam com palavras como
                fun, val, var ou class. Ou falta uma dessas palavras, ou uma chave } fechou antes
                da hora.""");
        ESCRITA.put("Expecting member declaration", """
                Direto dentro de uma classe só cabem declarações, que começam com palavras como
                val, var, fun ou init.""");
        ESCRITA.put("Unexpected tokens", """
                O Kotlin entendeu que uma instrução já tinha acabado e achou mais coisa na mesma
                linha. Falta um símbolo entre as duas partes, ou uma palavra foi trocada.""");
        ESCRITA.put("Expecting property name", """
                Depois de val ou var vem o nome que você quer dar ao valor.""");
        ESCRITA.put("Expecting 'catch' or 'finally'", """
                Um try sozinho não serve para nada: ele precisa de um catch ou de um finally.""");
        ESCRITA.put("no space or comments before '@'", """
                O rótulo vem colado no break ou no continue, sem espaço: break@nome.""");
        ESCRITA.put("Type expected", """
                Depois dos dois-pontos vem um tipo, como Int ou String.""");
        ESCRITA.put("Expecting an element", """
                Há algo solto que não encaixa nesse lugar. Veja se falta ou sobra um símbolo logo
                antes. Em Kotlin, o tipo vem depois do nome, como em val x: Int, e não antes.""");
        ESCRITA.put("", """
                O Kotlin não conseguiu ler essa linha: há um símbolo faltando, sobrando ou trocado.
                Olhe também um pouco antes de onde ele aponta.""");
    }

    static {
        explicar("""
                Os tipos não combinam: um valor de um tipo foi parar onde o Kotlin esperava outro.
                Na mensagem, expected é o tipo que ele queria, e actual, o que chegou.""",
                "INITIALIZER_TYPE_MISMATCH", "ASSIGNMENT_TYPE_MISMATCH", "ARGUMENT_TYPE_MISMATCH", "TYPE_MISMATCH");
        explicar("""
                O texto acabou na segunda aspa, e o Kotlin não sabe o que fazer com o que veio colado
                nela. Para escrever uma aspa dentro de um texto, ponha uma barra invertida antes.""",
                "LEADING_WHITESPACE_REQUIRED");
        explicar("""
                O valor devolvido não é do tipo que a função prometeu depois dos parênteses.""",
                "RETURN_TYPE_MISMATCH");
        explicar("""
                Uma condição precisa ser verdadeiro ou falso (Boolean). O que está aí é outra coisa.""",
                "CONDITION_TYPE_MISMATCH");
        explicar("""
                O Kotlin não conhece esse nome. Causas comuns: foi digitado diferente (maiúsculas e
                minúsculas contam), nunca foi declarado, só existe dentro de outro bloco { }, falta
                um import, ou não faz parte desse tipo de objeto.""",
                "UNRESOLVED_REFERENCE");
        explicar("""
                Esse nome existe, mas não para um valor desse tipo. Confira de que tipo é o que está
                antes do ponto, ou de cada lado do operador.""",
                "UNRESOLVED_REFERENCE_WRONG_RECEIVER");
        explicar("""
                O que foi declarado com val recebe um valor uma vez e nunca mais muda. Os parâmetros
                de uma função também são assim.""",
                "VAL_REASSIGNMENT");
        explicar("""
                A variável foi declarada, mas pode chegar a essa linha sem nenhum valor. O Kotlin
                não inventa um valor inicial.""",
                "UNINITIALIZED_VARIABLE");
        explicar("""
                O Kotlin descobre o tipo olhando o valor. Aqui não há nem valor nem tipo escrito,
                então ele não tem de onde tirar.""",
                "VARIABLE_WITH_NO_TYPE_NO_INITIALIZER", "PROPERTY_WITH_NO_TYPE_NO_INITIALIZER");
        explicar("""
                Uma propriedade da classe precisa nascer com um valor: na própria linha, no init ou
                no construtor.""",
                "MUST_BE_INITIALIZED", "MUST_BE_INITIALIZED_OR_BE_ABSTRACT", "MUST_BE_INITIALIZED_OR_BE_FINAL",
                "MUST_BE_INITIALIZED_OR_FINAL_OR_ABSTRACT");
        explicar("""
                O número não cabe nesse tipo. O Int vai até cerca de 2 bilhões.""",
                "INT_LITERAL_OUT_OF_RANGE");
        explicar("""
                Aspas simples guardam exatamente um caractere. Para textos, use aspas duplas.""",
                "TOO_MANY_CHARACTERS_IN_CHARACTER_LITERAL", "INCORRECT_CHARACTER_LITERAL", "EMPTY_CHARACTER_LITERAL");
        explicar("""
                Dentro de um texto, a barra invertida começa um código especial, como \\n. Essa
                combinação não existe.""",
                "ILLEGAL_ESCAPE");
        explicar("""
                Já existe algo com esse nome neste mesmo lugar. Para mudar o valor de uma variável,
                não repita o val nem o var.""",
                "REDECLARATION", "CLASSIFIER_REDECLARATION");
        explicar("""
                Há duas funções com o mesmo nome e os mesmos parâmetros. O Kotlin não saberia qual
                delas chamar.""",
                "CONFLICTING_OVERLOADS");
        explicar("""
                Esse valor pode ser null, e o Kotlin não deixa usá-lo como se nunca fosse. Use ?.
                para só continuar se houver valor, ?: para dar um valor reserva, ou confira antes
                com um if.""",
                "UNSAFE_CALL", "UNSAFE_OPERATOR_CALL", "UNSAFE_INFIX_CALL", "UNSAFE_IMPLICIT_INVOKE_CALL",
                "ITERATOR_ON_NULLABLE", "COMPONENT_FUNCTION_ON_NULLABLE");
        explicar("""
                Esse tipo não aceita null. Só aceitam null os tipos escritos com ? no final, como
                String?.""",
                "NULL_FOR_NONNULL_TYPE");
        explicar("""
                Você já conferiu o valor, mas ele pode mudar entre a conferência e o uso, então o
                Kotlin não confia nela. Guarde o valor em uma val e use essa val.""",
                "SMARTCAST_IMPOSSIBLE");
        explicar("""
                Um when que devolve valor precisa ter resposta para todos os casos possíveis. Algum
                ficou de fora: adicione o que falta ou um else.""",
                "NO_ELSE_IN_WHEN");
        explicar("""
                Um if usado como valor precisa ter resposta para os dois lados. Falta o else.""",
                "INVALID_IF_AS_EXPRESSION");
        explicar("""
                Em um when com um valor entre parênteses, cada caso também é um valor, e não uma
                condição com || ou &&. Para juntar vários valores em um caso, use vírgula.""",
                "CONFUSING_BRANCH_CONDITION_ERROR");
        explicar("""
                Em um when sem nada entre parênteses, cada caso é uma condição completa, verdadeira
                ou falsa. A vírgula não vale ali: use ||.""",
                "EXPECTED_CONDITION", "COMMA_IN_WHEN_CONDITION_WITHOUT_ARGUMENT");
        explicar("""
                Um = sozinho guarda um valor, e não pode ficar no meio de uma conta ou de uma
                condição. Para perguntar se dois valores são iguais, use ==.""",
                "ASSIGNMENT_IN_EXPRESSION_CONTEXT");
        explicar("""
                O else pega o que sobrou, então precisa ser o último caso do when.""",
                "ELSE_MISPLACED_IN_WHEN");
        explicar("""
                Não dá para trocar um item desta coleção: ela é só para leitura. As que podem mudar
                são criadas com mutableListOf e mutableMapOf.""",
                "NO_SET_METHOD");
        explicar("""
                A função trocada com override precisa devolver o mesmo tipo da original.""",
                "RETURN_TYPE_MISMATCH_ON_OVERRIDE");
        explicar("""
                Uma interface só diz o que deve existir, então não dá para criar um objeto dela.
                Crie um de uma classe que a cumpra.""",
                "INTERFACE_AS_FUNCTION");
        explicar("""
                O import pede algo que não existe com esse nome. Confira a grafia, inclusive as
                maiúsculas.""",
                "UNRESOLVED_IMPORT");
        explicar("""
                Uma função só pode ter um parâmetro com vararg.""",
                "MULTIPLE_VARARG_PARAMETERS");
        explicar("""
                Isso não é um valor, então não pode ser usado como se fosse. Em Kotlin, uma
                atribuição com = não devolve nada.""",
                "EXPRESSION_EXPECTED");
        explicar("""
                À esquerda do sinal de = precisa haver uma variável que possa receber o valor.""",
                "VARIABLE_EXPECTED");
        explicar("""
                Esses dois tipos nunca são iguais, então a comparação não faz sentido. Em um when,
                cada caso também é uma comparação com o valor entre parênteses.""",
                "EQUALITY_NOT_APPLICABLE", "INCOMPATIBLE_TYPES");
        explicar("""
                A função prometeu devolver um valor, mas há um caminho que chega ao fim sem passar
                por um return.""",
                "NO_RETURN_IN_FUNCTION_WITH_BLOCK_BODY");
        explicar("""
                Faltou passar um valor: a função ou a classe pede mais do que foi dado. A mensagem
                diz o nome do parâmetro que ficou sem valor.""",
                "NO_VALUE_FOR_PARAMETER");
        explicar("""
                Foram passados mais valores do que a função ou a classe pede.""",
                "TOO_MANY_ARGUMENTS");
        explicar("""
                Nenhum parâmetro tem esse nome. Ao escrever nome = valor, o nome precisa ser igual ao
                da declaração.""",
                "NAMED_PARAMETER_NOT_FOUND");
        explicar("""
                Falta escrever o tipo do parâmetro, como em nome: String. O Kotlin só o descobre
                sozinho em uma lambda entregue a uma função que já diz o que espera.""",
                "VALUE_PARAMETER_WITHOUT_EXPLICIT_TYPE");
        explicar("""
                Existem várias versões dessa função ou desse operador, mas nenhuma aceita esses
                tipos. Confira de que tipo é cada valor.""",
                "NONE_APPLICABLE", "INAPPLICABLE_CANDIDATE", "OVERLOAD_RESOLUTION_AMBIGUITY");
        explicar("""
                Isso é uma função. Para usar o que ela devolve, chame-a, com parênteses. Para falar
                da função em si, sem chamá-la, ponha :: antes do nome.""",
                "FUNCTION_CALL_EXPECTED");
        explicar("""
                Você colocou parênteses em algo que não é uma função.""",
                "FUNCTION_EXPECTED");
        explicar("""
                Isso só pode ser usado dentro da própria classe, porque foi declarado como private.
                Procure algo da classe que faça o que você quer.""",
                "INVISIBLE_REFERENCE");
        explicar("""
                De fora da classe, essa propriedade só pode ser lida: o set dela é private.""",
                "INVISIBLE_SETTER");
        explicar("""
                Em Kotlin, uma classe só pode ser estendida se for declarada com open.""",
                "FINAL_SUPERTYPE");
        explicar("""
                Uma função ou propriedade só pode ser trocada na classe filha se for declarada com
                open na classe mãe.""",
                "OVERRIDING_FINAL_MEMBER");
        explicar("""
                Já existe uma função igual na classe mãe ou na interface. Para trocá-la, é preciso
                dizer isso com a palavra override.""",
                "VIRTUAL_MEMBER_HIDDEN");
        explicar("""
                O override avisa que isso troca algo herdado, mas não há nada com esse nome e esses
                parâmetros. Costuma ser erro de digitação.""",
                "NOTHING_TO_OVERRIDE");
        explicar("""
                Ao estender uma classe, é preciso chamar o construtor dela, com parênteses. Só as
                interfaces ficam sem.""",
                "SUPERTYPE_NOT_INITIALIZED");
        explicar("""
                Uma interface não tem construtor, então o nome dela vem sem parênteses.""",
                "NO_CONSTRUCTOR", "SUPERTYPE_INITIALIZED_IN_INTERFACE");
        explicar("""
                A classe prometeu ter algo, por causa da classe mãe ou da interface, mas ainda não
                escreveu. A mensagem diz o que falta.""",
                "ABSTRACT_MEMBER_NOT_IMPLEMENTED", "ABSTRACT_CLASS_MEMBER_NOT_IMPLEMENTED",
                "ABSTRACT_MEMBER_NOT_IMPLEMENTED_BY_ENUM_ENTRY");
        explicar("""
                Uma classe abstrata é um molde incompleto: não dá para criar um objeto dela, só de
                uma classe que a complete.""",
                "CREATING_AN_INSTANCE_OF_ABSTRACT_CLASS", "SEALED_CLASS_CONSTRUCTOR_CALL");
        explicar("""
                Uma função sem corpo só é permitida em uma interface, ou com abstract em uma classe
                abstrata.""",
                "NON_ABSTRACT_FUNCTION_WITH_NO_BODY", "ABSTRACT_FUNCTION_IN_NON_ABSTRACT_CLASS");
        explicar("""
                Em uma data class, todo parâmetro do construtor precisa de val ou var.""",
                "DATA_CLASS_NOT_PROPERTY_PARAMETER");
        explicar("""
                Uma data class precisa de pelo menos um parâmetro no construtor.""",
                "DATA_CLASS_WITHOUT_PARAMETERS");
        explicar("""
                Só dá para separar em partes, com val (a, b) = x, um objeto que saiba se dividir,
                como os de uma data class. Este não sabe, ou tem menos partes do que você pediu.""",
                "COMPONENT_FUNCTION_MISSING");
        explicar("""
                O const val é para valores já conhecidos na hora de compilar. Este depende de algo
                que só se sabe com o programa rodando.""",
                "CONST_VAL_WITH_NON_CONST_INITIALIZER", "NON_CONST_VAL_USED_IN_CONSTANT_EXPRESSION");
        explicar("""
                O const val só pode ficar fora de qualquer função e classe, ou dentro de um object.""",
                "CONST_VAL_NOT_TOP_LEVEL_OR_OBJECT");
        explicar("""
                Essa palavra não pode ser usada nesse tipo de declaração.""",
                "WRONG_MODIFIER_TARGET", "INAPPLICABLE_LATEINIT_MODIFIER");
        explicar("""
                Quem tem get próprio, calculado, não guarda valor. Então não pode ter também um
                valor inicial.""",
                "PROPERTY_INITIALIZER_NO_BACKING_FIELD");
        explicar("""
                Uma propriedade de extensão não guarda nada: o valor precisa ser calculado em um
                get().""",
                "EXTENSION_PROPERTY_WITH_BACKING_FIELD", "EXTENSION_PROPERTY_MUST_HAVE_ACCESSORS_OR_BE_ABSTRACT");
        explicar("""
                Uma val não muda, então não pode ter um set. Se o valor precisa mudar, use var.""",
                "VAL_WITH_SETTER");
        explicar("""
                Uma função que pausa, marcada com suspend, só pode ser chamada de outra função
                suspend ou de dentro de uma corrotina, como a do runBlocking.""",
                "ILLEGAL_SUSPEND_FUNCTION_CALL", "NON_LOCAL_SUSPENSION_POINT");
        explicar("""
                O tipo passado não cumpre a condição que a função ou a classe exige depois dos
                dois-pontos, como em T : Comparable<T>.""",
                "UPPER_BOUND_VIOLATED");
        explicar("""
                O Kotlin não conseguiu descobrir o tipo sozinho. Escreva-o, entre < > ou depois do
                nome.""",
                "CANNOT_INFER_PARAMETER_TYPE", "CANNOT_INFER_VALUE_PARAMETER_TYPE", "CANNOT_INFER_IT_PARAMETER_TYPE",
                "NEW_INFERENCE_ERROR");
        explicar("""
                Com o programa rodando, o tipo entre < > já foi esquecido, então não dá para
                perguntar por ele. A saída é uma função inline com o tipo marcado com reified.""",
                "CANNOT_CHECK_FOR_ERASED", "TYPE_PARAMETER_AS_REIFIED", "TYPE_PARAMETER_IS_NOT_AN_EXPRESSION");
        explicar("""
                O reified só funciona em funções inline.""",
                "REIFIED_TYPE_PARAMETER_NO_INLINE");
        explicar("""
                Um tipo marcado com out só pode sair da classe, e um marcado com in só pode entrar.
                Aqui ele está no sentido contrário.""",
                "TYPE_VARIANCE_CONFLICT_ERROR");
        explicar("""
                A quantidade de tipos entre < > não bate com a que foi declarada.""",
                "WRONG_NUMBER_OF_TYPE_ARGUMENTS", "NO_TYPE_ARGUMENTS_ON_RHS");
        explicar("""
                Para ser usada sem ponto e sem parênteses, no meio de dois valores, a função precisa
                ser declarada com infix.""",
                "INFIX_MODIFIER_REQUIRED");
        explicar("""
                Para um símbolo como + ou [ ] funcionar, a função correspondente precisa ser
                declarada com operator.""",
                "OPERATOR_MODIFIER_REQUIRED");
        explicar("""
                O for só percorre faixas, listas e outras coleções. Isso não é nenhuma delas.""",
                "ITERATOR_MISSING", "ITERATOR_AMBIGUITY");
        explicar("""
                O break e o continue só funcionam dentro de um laço.""",
                "BREAK_OR_CONTINUE_OUTSIDE_A_LOOP", "NOT_A_LOOP_LABEL");
        explicar("""
                Não existe nenhum laço nem função com esse rótulo por perto.""",
                "UNRESOLVED_LABEL");
        explicar("""
                Dentro dessa lambda, o return sozinho tentaria sair da função de fora, o que aqui
                não é permitido. A última linha da lambda já é o valor que ela devolve.""",
                "RETURN_NOT_ALLOWED");
        explicar("""
                Isso só pode ser delegado, com by, a uma interface.""",
                "DELEGATION_NOT_TO_INTERFACE");
        explicar("""
                Isso só existe para avisar que não deve ser usado: nunca faz o que parece. A mensagem
                diz por quê.""",
                "DEPRECATION_ERROR");
        explicar("""
                O throw só lança objetos de exceção, e isso não é um deles.""",
                "THROWABLE_TYPE_MISMATCH");
        explicar("""
                Uma classe sozinha não é um valor. Ou falta criar um objeto dela, com parênteses, ou,
                dentro de um when, falta perguntar pelo tipo, com is.""",
                "NO_COMPANION_OBJECT");
    }

    static {
        EXCECOES.put("NotImplementedError", """
                O programa chegou a um TODO(), que marca algo que ainda falta escrever. A mensagem
                diz o quê.""");
        EXCECOES.put("UninitializedPropertyAccessException", """
                Uma propriedade lateinit foi usada antes de receber um valor.""");
        EXCECOES.put("NullPointerException", """
                Um valor era null onde não podia ser. Em Kotlin, isso quase sempre vem de um !!, que
                garante ao compilador que há um valor ali.""");
        EXCECOES.put("IndexOutOfBoundsException", """
                Você pediu uma posição que não existe. As posições começam em 0, então a última é o
                tamanho menos 1.""");
        EXCECOES.put("StackOverflowError", """
                Uma função ficou chamando a si mesma sem parar até acabar a memória da pilha.""");
        EXCECOES.put("NumberFormatException", """
                O programa tentou converter para número um texto que não é um número.""");
        EXCECOES.put("UnsupportedOperationException", """
                Esse objeto não aceita a operação. O caso típico é tentar mudar uma lista que é só
                para leitura.""");
        EXCECOES.put("ConcurrentModificationException", """
                A lista foi alterada enquanto um for a percorria.""");
        EXCECOES.put("NoSuchElementException", """
                Você pediu um elemento de onde não havia nenhum.""");
        EXCECOES.put("ClassCastException", """
                O objeto não é do tipo para o qual você tentou convertê-lo com as.""");
        EXCECOES.put("ArithmeticException", """
                Conta impossível. Quase sempre é uma divisão inteira por zero.""");
        EXCECOES.put("TimeoutCancellationException", """
                O tempo dado ao withTimeout acabou antes de o trabalho terminar.""");
        EXCECOES.put("IllegalArgumentException", """
                Uma função recebeu um valor que ela não aceita.""");
        EXCECOES.put("IllegalStateException", """
                Algo foi pedido na hora errada, quando o objeto não estava pronto para isso.""");
        EXCECOES.put("OutOfMemoryError", """
                A memória acabou. Costuma ser uma lista que cresce dentro de um laço sem fim.""");
        EXCECOES.put("Exception in thread", """
                O programa lançou uma exceção que ninguém capturou, e caiu. O nome dela vem antes dos
                dois-pontos, e as linhas de baixo mostram onde foi.""");
        // Sobra a mensagem do Java que não achou a main, que vem no idioma do sistema.
        EXCECOES.put("", """
                O programa não tem por onde começar. Ele precisa de uma função chamada main, com
                letra minúscula e sem parâmetros: fun main() { }""");
    }

    private static void explicar(String texto, String... codigos) {
        for (String codigo : codigos) COMPILADOR.put(codigo, texto);
    }

    static Optional<String> explicar(Resultado resultado) {
        return switch (resultado) {
            case Resultado.NaoCompila(var erros) -> explicar(erros.getFirst());
            case Resultado.Falhou(var saida) -> saida.lines()
                    .filter(l -> l.startsWith("Exception in thread") || l.matches("Error?: .*(main|principal).*"))
                    .findFirst()
                    .flatMap(queda -> procurar(EXCECOES, queda));
            case Resultado.NaoTerminou _ -> Optional.of("""
                    O programa não parou sozinho e precisei encerrá-lo. Procure um laço cuja
                    condição nunca fica falsa.""");
            case Resultado.Passou _, Resultado.SaidaDiferente _ -> Optional.empty();
        };
    }

    static Optional<String> explicar(Resultado.Erro erro) {
        if (erro.codigo().equals("SYNTAX")) {
            return procurar(ESCRITA, erro.mensagem());
        }
        if (erro.mensagem().contains("Literals must be surrounded by whitespace")) { // no Kotlin 2.4
            return Optional.of(COMPILADOR.get("LEADING_WHITESPACE_REQUIRED"));
        }
        if (erro.codigo().endsWith("TYPE_MISMATCH")) {
            if (SO_FALTOU_O_NULL.matcher(erro.mensagem()).find()) return Optional.of(PODE_SER_NULL);
            if (erro.mensagem().contains("'Throwable' was expected")) return Optional.of(NAO_E_EXCECAO);
            if (erro.mensagem().contains("expected 'Unit'")) return Optional.of(NAO_PROMETEU_NADA);
        }
        return Optional.ofNullable(COMPILADOR.get(erro.codigo()));
    }

    /** O primeiro texto cuja chave aparece na mensagem. */
    private static Optional<String> procurar(Map<String, String> textos, String mensagem) {
        return textos.entrySet().stream()
                .filter(e -> mensagem.contains(e.getKey()))
                .map(Map.Entry::getValue)
                .findFirst();
    }
}
