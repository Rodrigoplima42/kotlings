// Exercício 20: A última letra
//
// Cada letra de um texto tem uma posição, e a primeira é a 0. Com colchetes,
// você pega a letra de uma posição. O length diz quantas letras há.

fun main() {
    val palavra = "Kotlin"
    val primeira = palavra[0]
    val ultima = palavra[palavra.length - 1]

    igual("primeira", primeira, 'K')
    igual("ultima", ultima, 'n')
}
