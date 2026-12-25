// Exercício 38: O que a função devolve
//
// O return devolve um valor a quem chamou. O tipo desse valor vem depois dos
// parênteses, com dois-pontos. Sem isso, a função promete não devolver nada.

fun main() {
    igual("somar(2, 3)", somar(2, 3), 5)
    igual("somar(10, -4)", somar(10, -4), 6)
}

fun somar(a: Int, b: Int): Int {
    return a + b
}
