// Exercício 11: Primeiro o valor, depois o uso
//
// Uma val pode ser declarada em uma linha e receber o valor em outra, desde que
// o tipo esteja escrito. O que não pode é usá-la antes de ela ter um valor.

fun main() {
    val total: Int
    igual("total", total, 30)
    total = 10 + 20
}
