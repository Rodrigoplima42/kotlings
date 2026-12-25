// Exercício 75: Aberta para herdar
//
// Uma classe pode estender outra e herdar o que ela tem, com dois-pontos. Em
// Kotlin, as classes nascem fechadas: a classe mãe precisa permitir isso com a
// palavra open.

fun main() {
    val gato = Gato()
    igual("gato.nome", gato.nome, "gato")
}

open class Animal(val nome: String)

class Gato : Animal("gato")
