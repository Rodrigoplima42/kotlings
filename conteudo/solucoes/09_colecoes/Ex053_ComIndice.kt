// Exercício 53: O item e a posição
//
// Um for comum dá só o item. Com withIndex(), cada volta traz um par, a posição
// e o item, que pode ser separado em dois nomes entre parênteses.
//
// Saída esperada:
//   1. Ana
//   2. Beto
//   3. Caio

fun main() {
    val podio = listOf("Ana", "Beto", "Caio")
    for ((i, nome) in podio.withIndex()) {
        println("${i + 1}. $nome")
    }
}
