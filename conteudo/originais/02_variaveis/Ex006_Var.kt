// Exercício 6: Quando o valor muda
//
// O que nasce com val nunca mais muda. Se o valor precisa mudar, a palavra é
// var.
//
// O costume em Kotlin é usar val sempre que der, e var só quando for preciso.

fun main() {
    val pontos = 10
    pontos = pontos + 5

    igual("pontos", pontos, 15)
}
