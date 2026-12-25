// Exercício 64: Separando em grupos
//
// O groupBy separa uma lista em grupos. O bloco diz a que grupo cada item
// pertence, e o resultado é um mapa de cada grupo para a lista dos seus itens.
//
// Agrupe as frutas pela primeira letra. Em um texto, first() dá a primeira
// letra, e last(), a última.

fun main() {
    val frutas = listOf("abacaxi", "banana", "ameixa")
    val porLetra = frutas.groupBy { it.first() }

    igual("porLetra['a']", porLetra['a'], listOf("abacaxi", "ameixa"))
    igual("porLetra.keys", porLetra.keys, setOf('a', 'b'))
}
