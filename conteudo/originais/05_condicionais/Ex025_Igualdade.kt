// Exercício 25: Igual ou o mesmo?
//
// == pergunta se dois valores são iguais por dentro. === pergunta se são
// exatamente o mesmo objeto na memória, o que quase nunca é o que você quer.

fun main() {
    val senha = "abacate"
    val digitada = "ABACATE".lowercase()
    val acertou = senha === digitada

    igual("acertou", acertou, true)
}
