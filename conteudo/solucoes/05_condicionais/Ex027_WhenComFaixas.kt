// Exercício 27: Dentro de uma faixa
//
// Uma faixa é escrita com dois pontos seguidos: 1..5 vai de 1 até 5, incluindo
// os dois. A palavra in pergunta se um valor está dentro dela, também em um
// when.

fun main() {
    val idade = 15
    val fase = when (idade) {
        in 0..11 -> "criança"
        in 12..17 -> "adolescente"
        else -> "adulto"
    }

    igual("fase", fase, "adolescente")
}
