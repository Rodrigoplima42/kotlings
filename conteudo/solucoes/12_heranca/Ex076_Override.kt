// Exercício 76: Trocando o que foi herdado
//
// A classe filha pode trocar uma função da mãe. A mãe permite com open, e a
// filha confirma com override, para ninguém trocar uma função sem querer.

fun main() {
    igual("Animal().som()", Animal().som(), "...")
    igual("Cachorro().som()", Cachorro().som(), "au au")
}

open class Animal {
    open fun som() = "..."
}

class Cachorro : Animal() {
    override fun som() = "au au"
}
