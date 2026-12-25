// Exercício 77: Um molde incompleto
//
// Uma classe abstrata não pode ter objetos. Uma função abstrata não tem corpo:
// cada classe filha é obrigada a escrever o seu. Tudo o que é abstract já vem
// aberto.
//
// A área de um quadrado é o lado vezes o lado.

fun main() {
    val forma: Forma = Quadrado(3)
    igual("forma.area()", forma.area(), 9)
}

abstract class Forma {
    abstract fun area(): Int
}

class Quadrado(val lado: Int) : Forma() {
    override fun area() = lado * lado
}
