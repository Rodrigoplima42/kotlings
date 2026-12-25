// Exercício 51: Uma lista de um tipo só
//
// listOf cria uma lista. O tipo dos itens pode ser escrito entre < >: uma
// List<Int> só guarda inteiros. As posições começam em 0, como nos textos.

fun main() {
    val numeros = listOf<Int>(1, 2, "3")

    igual("numeros[0]", numeros[0], 1)
    igual("numeros.sum()", numeros.sum(), 6)
}
