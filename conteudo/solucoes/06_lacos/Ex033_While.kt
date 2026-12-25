// Exercício 33: Enquanto
//
// O while repete o bloco enquanto a condição for verdadeira. Algo dentro do
// bloco precisa mudar a condição, ou ele nunca acaba.
//
// O n-- diminui n em 1.
//
// Saída esperada:
//   3
//   2
//   1
//   Já!

fun main() {
    var n = 3
    while (n > 0) {
        println(n)
        n--
    }
    println("Já!")
}
