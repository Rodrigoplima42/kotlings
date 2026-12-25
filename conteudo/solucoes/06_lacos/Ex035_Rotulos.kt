// Exercício 35: Saindo de dois laços
//
// Dentro de dois laços, o break só sai do de dentro. Para sair do de fora, dê
// um nome a ele, com @ no fim, e use esse nome no break:
//
//     linhas@ for (y in 1..3) { ... break@linhas ... }
//
// Ache os dois primeiros números que, multiplicados, dão 42.

fun main() {
    var achado = ""
    busca@ for (a in 1..9) {
        for (b in 1..9) {
            if (a * b == 42) {
                achado = "$a x $b"
                break@busca
            }
        }
    }

    igual("achado", achado, "6 x 7")
}
