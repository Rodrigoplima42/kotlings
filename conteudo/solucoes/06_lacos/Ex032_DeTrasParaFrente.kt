// Exercício 32: De trás para a frente
//
// Uma faixa com .. só sobe: 10..0 é vazia, e o laço não roda nenhuma vez. Para
// descer, a palavra é downTo. O step diz de quanto em quanto.
//
// Saída esperada:
//   10
//   5
//   0
//   fim

fun main() {
    for (n in 10 downTo 0 step 5) {
        println(n)
    }
    println("fim")
}
