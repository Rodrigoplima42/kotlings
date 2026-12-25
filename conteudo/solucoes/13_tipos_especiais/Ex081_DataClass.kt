// Exercício 81: Uma classe para guardar dados
//
// Dois objetos comuns só são iguais se forem o mesmo. Em uma data class, a
// comparação é feita pelo conteúdo, e o objeto também ganha um texto legível,
// sem você escrever nada.

fun main() {
    val a = Ponto(1, 2)
    val b = Ponto(1, 2)

    igual("a == b", a == b, true)
    igual("a.toString()", a.toString(), "Ponto(x=1, y=2)")
}

data class Ponto(val x: Int, val y: Int)
