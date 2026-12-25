// Exercício 57: Da chave para o valor
//
// Um mapa liga chaves a valores. Entre colchetes, você dá a chave e recebe o
// valor. Se a chave não existir, recebe null, e por isso o tipo é Int?, e não
// Int.
//
// De um item que não está no mapa, há 0 no estoque.

val estoque = mapOf("caneta" to 10, "caderno" to 4)

fun main() {
    igual("quantos(\"caneta\")", quantos("caneta"), 10)
    igual("quantos(\"régua\")", quantos("régua"), 0)
}

fun quantos(item: String): Int {
    return estoque[item] ?: 0
}
