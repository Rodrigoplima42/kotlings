// Exercício 52: Para ler e para mudar
//
// O que listOf cria é só para leitura: não dá para acrescentar nem tirar itens.
// Para isso, use mutableListOf.

fun main() {
    val compras = listOf("pão")
    compras.add("leite")

    igual("compras", compras, listOf("pão", "leite"))
}
