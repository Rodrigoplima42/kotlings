// Exercício 82: Igual, menos em um ponto
//
// Em vez de mudar um objeto, o costume em Kotlin é criar outro, parecido. Toda
// data class tem a função copy(): você diz só o que muda, pelo nome, e o resto
// é copiado.
//
//     val maior = caixa.copy(altura = 20)
//
// Mantenha as propriedades com val.

fun main() {
    val pedido = Pedido("pizza", false)
    pedido.pago = true
    val quitado = pedido

    igual("quitado", quitado, Pedido("pizza", true))
    igual("pedido", pedido, Pedido("pizza", false))
}

data class Pedido(val item: String, val pago: Boolean)
