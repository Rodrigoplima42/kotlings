// Exercício 42: Quantos valores quiser
//
// Com vararg antes do nome, o parâmetro aceita qualquer quantidade de valores.
// Dentro da função, eles podem ser percorridos com um for.

fun main() {
    igual("somarTudo(1, 2, 3)", somarTudo(1, 2, 3), 6)
    igual("somarTudo()", somarTudo(), 0)
}

fun somarTudo(vararg numeros: Int): Int {
    var total = 0
    for (n in numeros) total += n
    return total
}
