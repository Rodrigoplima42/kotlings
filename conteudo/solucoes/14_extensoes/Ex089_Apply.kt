// Exercício 89: Arrumando um objeto novo
//
// O apply e o run rodam um bloco dentro de um objeto, onde as propriedades dele
// podem ser usadas direto. A diferença é o que sobra: o run devolve o resultado
// do bloco, e o apply devolve o próprio objeto.

fun main() {
    val janela = Janela().apply {
        titulo = "Olá"
        largura = 80
    }

    igual("janela.titulo", janela.titulo, "Olá")
    igual("janela.largura", janela.largura, 80)
}

class Janela {
    var titulo = ""
    var largura = 0
}
