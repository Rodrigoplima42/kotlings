// Exercício 90: O sinal de mais nos seus tipos
//
// O + de Kotlin é uma função chamada plus. Se a sua classe tiver uma, e ela for
// marcada com operator, o sinal passa a funcionar nos seus objetos.

fun main() {
    val soma = Vetor(1, 2) + Vetor(10, 20)
    igual("soma", soma, Vetor(11, 22))
}

data class Vetor(val x: Int, val y: Int) {
    operator fun plus(outro: Vetor) = Vetor(x + outro.x, y + outro.y)
}
