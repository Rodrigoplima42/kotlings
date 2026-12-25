// Exercício 31: Até antes do fim
//
// A faixa 0..3 inclui o 3. Para parar antes do último, escreva 0..<3, que dá 0,
// 1 e 2. É o que você quer para percorrer posições, que começam em 0.
//
// Saída esperada:
//   0: s
//   1: o
//   2: l

fun main() {
    val palavra = "sol"
    for (i in 0..<palavra.length) {
        println("$i: ${palavra[i]}")
    }
}
