// Exercício 61: Uma função que recebe outra
//
// Uma função também tem um tipo, que diz o que entra e o que sai: (Int) ->
// String recebe um Int e devolve um String. Uma que não recebe nem devolve nada
// é () -> Unit.
//
// Se o último parâmetro é uma função, a lambda pode ficar fora dos parênteses.
//
// Saída esperada:
//   toc
//   toc
//   toc

fun main() {
    repetir(3) { println("toc") }
}

fun repetir(vezes: Int, acao: () -> Unit) {
    for (i in 1..vezes) acao()
}
