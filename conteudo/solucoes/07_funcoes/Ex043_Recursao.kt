// Exercício 43: A função que chama a si mesma
//
// Uma função pode chamar a si mesma, com um problema menor a cada vez. Precisa
// haver um caso em que ela responde direto, ou isso nunca acaba.
//
// O fatorial de 4 é 4 * 3 * 2 * 1. O fatorial de 1 é 1.

fun main() {
    igual("fatorial(1)", fatorial(1), 1)
    igual("fatorial(4)", fatorial(4), 24)
}

fun fatorial(n: Int): Int {
    if (n <= 1) return 1
    return n * fatorial(n - 1)
}
