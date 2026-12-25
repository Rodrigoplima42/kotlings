// Exercício 92: Um tipo qualquer, mas nem tanto
//
// Em fun <T>, T é um tipo que só será escolhido em cada chamada. Como ele pode
// ser qualquer um, o Kotlin não deixa fazer com ele nada que nem todos saibam
// fazer. Com dois-pontos, você exige algo do tipo:
//
//     fun <T : Number> metade(n: T) = n.toDouble() / 2
//
// Quem sabe se comparar com > é um Comparable<T>.

fun main() {
    igual("maior(3, 8)", maior(3, 8), 8)
    igual("maior(\"uva\", \"kiwi\")", maior("uva", "kiwi"), "uva")
}

fun <T : Comparable<T>> maior(a: T, b: T): T {
    return if (a > b) a else b
}
