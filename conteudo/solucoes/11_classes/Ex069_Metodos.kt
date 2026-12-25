// Exercício 69: O que o objeto faz
//
// Uma função dentro da classe pode ler e mudar as propriedades do objeto. Uma
// conta sozinha, sem ninguém para guardar o resultado, não muda nada.

fun main() {
    val contador = Contador()
    contador.somar()
    contador.somar()

    igual("contador.valor", contador.valor, 2)
}

class Contador {
    var valor = 0

    fun somar() {
        valor = valor + 1
    }
}
