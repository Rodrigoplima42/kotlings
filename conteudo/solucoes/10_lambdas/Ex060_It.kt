// Exercício 60: O nome que já vem pronto
//
// Se a lambda tem um parâmetro só, você pode deixar de lado o nome e a seta. O
// valor se chama, então, it.
//
// O map aplica a lambda a cada item e devolve uma lista com os resultados.

fun main() {
    val numeros = listOf(1, 2, 3)
    val dezenas = numeros.map { it * 10 }

    igual("dezenas", dezenas, listOf(10, 20, 30))
}
