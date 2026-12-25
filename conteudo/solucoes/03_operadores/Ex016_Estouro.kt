// Exercício 16: Grande demais para um Int
//
// Um Int vai até 2.147.483.647. Se uma conta passa disso, o Kotlin não avisa: o
// resultado dá a volta e sai errado, às vezes negativo. O Long vai muito além,
// e se escreve com um L no fim: 30L.
//
// Os traços dentro do número só ajudam a ler.

fun main() {
    val milissegundosPorDia = 86_400_000
    val milissegundosPorMes = milissegundosPorDia * 30L

    igual("milissegundosPorMes", milissegundosPorMes, 2_592_000_000)
}
