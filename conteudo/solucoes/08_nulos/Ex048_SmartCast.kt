// Exercício 48: Depois de conferir
//
// Se você confere que um valor não é null, o Kotlin se lembra disso: dali em
// diante, ele trata o valor como um tipo comum, sem ?.
//
// Se não houver texto, a função deve devolver "silêncio". Resolva com um if.

fun main() {
    igual("gritar(\"gol\")", gritar("gol"), "GOL!")
    igual("gritar(null)", gritar(null), "silêncio")
}

fun gritar(texto: String?): String {
    if (texto == null) return "silêncio"
    return texto.uppercase() + "!"
}
