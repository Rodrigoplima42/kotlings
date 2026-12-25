// Exercício 80: Deixando para outro
//
// Uma classe pode cumprir uma interface repassando tudo para outro objeto, que
// já sabe fazer aquilo. É a palavra by que faz isso:
//
//     class Estagiario(chefe: Trabalhador) : Trabalhador by chefe
//
// O que a classe escrever com override continua sendo dela.

fun main() {
    val carro = Carro(Eletrico())
    igual("carro.ligar()", carro.ligar(), "zum")
    igual("carro.desligar()", carro.desligar(), "carro desligado")
}

interface Motor {
    fun ligar(): String
    fun desligar(): String
}

class Eletrico : Motor {
    override fun ligar() = "zum"
    override fun desligar() = "..."
}

class Carro(motor: Motor) : Motor by motor {
    override fun desligar() = "carro desligado"
}
