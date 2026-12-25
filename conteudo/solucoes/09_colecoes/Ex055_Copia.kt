// Exercício 55: Dois nomes, uma lista
//
// Dar um segundo nome a uma lista não faz outra lista: os dois nomes apontam
// para a mesma. Para ter uma cópia que possa mudar sozinha, use
// toMutableList().

fun main() {
    val original = mutableListOf(1, 2, 3)
    val copia = original.toMutableList()
    copia.add(4)

    igual("copia", copia, listOf(1, 2, 3, 4))
    igual("original", original, listOf(1, 2, 3))
}
