// Exercício 71: Ler, sim; mudar, não
//
// Com private set embaixo de uma propriedade, qualquer um pode lê-la, mas só a
// própria classe pode mudá-la. Quem está de fora usa as funções que a classe
// oferece.
//
// Deposite 50 sem mexer na classe.

fun main() {
    val conta = Conta()
    conta.depositar(50)

    igual("conta.saldo", conta.saldo, 50)
}

class Conta {
    var saldo = 0
        private set

    fun depositar(valor: Int) {
        require(valor > 0)
        saldo += valor
    }
}
