// Exercício 54: Tirar enquanto percorre
//
// Tirar itens de uma lista no meio de um for que a percorre derruba o programa.
// O removeAll recebe um bloco com uma condição e tira todos os itens que a
// cumprem. No bloco, cada item se chama it.
//
//     nomes.removeAll { it == "Ana" }
//
// Tire os números negativos.

fun main() {
    val saldos = mutableListOf(30, -10, -5, 80)
    for (saldo in saldos) {
        if (saldo < 0) saldos.remove(saldo)
    }

    igual("saldos", saldos, listOf(30, 80))
}
