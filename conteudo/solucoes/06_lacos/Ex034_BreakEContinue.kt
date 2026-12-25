// Exercício 34: Pular e parar
//
// O continue abandona só a volta atual e segue para a próxima. O break encerra
// o laço inteiro.
//
// O programa deve pular o 3 e parar ao chegar no 6.
//
// Saída esperada:
//   1
//   2
//   4
//   5

fun main() {
    for (n in 1..10) {
        if (n == 3) continue
        if (n == 6) break
        println(n)
    }
}
