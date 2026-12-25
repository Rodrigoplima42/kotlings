// Exercício 94: Tentar e ter um plano B
//
// O bloco try tenta algo que pode dar errado. Se uma exceção for lançada, o
// catch do tipo dela assume. Como o if, o try também dá um valor.
//
// Um texto que não é um número deve valer 0.

fun main() {
    igual("numero(\"42\")", numero("42"), 42)
    igual("numero(\"abc\")", numero("abc"), 0)
}

fun numero(texto: String): Int = try {
    texto.toInt()
} catch (e: NumberFormatException) {
    0
}
