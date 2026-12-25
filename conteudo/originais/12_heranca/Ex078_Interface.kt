// Exercício 78: O que a classe promete fazer
//
// Uma interface diz o que uma classe sabe fazer. Ela não guarda nada nem tem
// construtor. Uma classe só pode ter uma mãe, mas pode cumprir várias
// interfaces.

fun main() {
    val pato = Pato()
    igual("pato.nadar()", pato.nadar(), "nadando")
    igual("pato.voar()", pato.voar(), "voando")
}

interface Nadador {
    fun nadar(): String
}

interface Voador {
    fun voar(): String
}

class Pato : Nadador(), Voador() {
    override fun nadar() = "nadando"
    override fun voar() = "voando"
}
