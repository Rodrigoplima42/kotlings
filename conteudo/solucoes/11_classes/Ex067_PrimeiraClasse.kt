// Exercício 67: O molde e o objeto
//
// Uma classe é um molde. Para ter um objeto, chame a classe como se fosse uma
// função, com parênteses. Kotlin não usa a palavra new.

fun main() {
    val gato = Gato()

    igual("gato.miar()", gato.miar(), "miau")
}

class Gato {
    fun miar() = "miau"
}
