// Exercício 58: Ordenar por quê?
//
// sorted() devolve uma lista nova na ordem natural, que é a alfabética para os
// textos. sortedBy recebe um bloco que diz o que comparar em cada item, chamado
// it.
//
//     pessoas.sortedBy { it.idade }
//
// Coloque os nomes do mais curto para o mais comprido.

fun main() {
    val nomes = listOf("Marcela", "Zé", "Alice")
    val porTamanho = nomes.sortedBy { it.length }

    igual("porTamanho", porTamanho, listOf("Zé", "Alice", "Marcela"))
    igual("nomes", nomes, listOf("Marcela", "Zé", "Alice"))
}
