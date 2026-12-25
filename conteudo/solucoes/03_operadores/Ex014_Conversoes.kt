// Exercício 14: Pedindo a conversão
//
// Um Int não vira Long nem Double sozinho. Quem converte é você, chamando
// toLong(), toDouble(), toInt() ou toString() no valor.
//
// Long é um inteiro maior do que o Int.

fun main() {
    val pessoas: Int = 3
    val total: Long = pessoas.toLong()
    val preco = 9.99

    igual("total", total, 3L)
    igual("preco.toInt()", preco.toInt(), 9)
}
