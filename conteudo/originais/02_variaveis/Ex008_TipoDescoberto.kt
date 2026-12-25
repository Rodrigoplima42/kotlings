// Exercício 8: O Kotlin descobre o tipo
//
// Você quase nunca precisa escrever o tipo: o Kotlin olha o valor e descobre
// sozinho. Mas ele só consegue se houver um valor para olhar.

fun main() {
    val ano = 2011
    val linguagem
    linguagem = "Kotlin"

    igual("ano", ano, 2011)
    igual("linguagem", linguagem, "Kotlin")
}
