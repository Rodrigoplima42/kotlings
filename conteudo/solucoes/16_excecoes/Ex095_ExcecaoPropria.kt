// Exercício 95: Uma exceção sua
//
// O throw interrompe tudo e lança uma exceção. Para criar um tipo seu, estenda
// a classe Exception, passando a mensagem para ela.

class SaldoInsuficiente(mensagem: String) : Exception(mensagem)

fun sacar(saldo: Int, valor: Int): Int {
    if (valor > saldo) throw SaldoInsuficiente("faltam ${valor - saldo}")
    return saldo - valor
}

fun main() {
    igual("sacar(100, 30)", sacar(100, 30), 70)
    lanca<SaldoInsuficiente>("sacar(100, 500)") { sacar(100, 500) }
}
