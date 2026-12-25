package kotlings;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Colore os exemplos de código da teoria, como um editor faria. */
final class Realce {
    // A ordem importa: dentro de um texto ou de um comentário, nada mais é colorido.
    // Palavras como data, value e open também servem de nome, então só contam antes de outra palavra.
    private static final Pattern PARTES = Pattern.compile("""
            (?<texto>"{3}[\\s\\S]*?"{3}|"(?:\\\\.|[^"\\\\\\n])*"|'(?:\\\\.|[^'\\\\\\n])+')
            |(?<comentario>//.*|/\\*[\\s\\S]*?\\*/)
            |(?<palavra>\\b(?:as|break|class|continue|do|else|false|for|fun|if|in|interface|is|null|object
                |return|super|this|throw|true|try|typealias|val|var|when|while)\\b
                |\\b(?:abstract|by|catch|companion|const|data|enum|import|infix|inline|inner|internal|lateinit
                |open|operator|out|override|package|private|protected|public|reified|sealed|suspend|tailrec
                |value|vararg)\\b(?=\\ +[\\w(])
                |\\b(?:finally|init)\\b(?=\\ *\\{)
                |\\b(?:get\\b(?=\\(\\)\\ *[={])|set\\b(?=(?:\\(\\w+\\)\\ *[={])|$)))
            |(?<tipo>\\b[A-Z]\\w*)
            |(?<numero>\\b\\d[\\d_]*(?:\\.\\d+)?L?\\b)
            |(?<anotacao>@\\w+)""", Pattern.COMMENTS | Pattern.MULTILINE | Pattern.UNICODE_CHARACTER_CLASS);

    private Realce() {}

    static String colorir(String codigo) {
        return PARTES.matcher(codigo).replaceAll(parte -> Matcher.quoteReplacement(cor((Matcher) parte)));
    }

    private static String cor(Matcher parte) {
        String s = parte.group();
        if (parte.group("comentario") != null) return Terminal.verde(s);
        if (parte.group("palavra") != null) return Terminal.magenta(s);
        if (parte.group("texto") != null || parte.group("numero") != null) return Terminal.amarelo(s);
        return Terminal.ciano(s);
    }
}
