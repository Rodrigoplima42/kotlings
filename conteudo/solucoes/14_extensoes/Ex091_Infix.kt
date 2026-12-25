// Exercício 91: Sem ponto e sem parênteses
//
// Uma função de um parâmetro só, marcada com infix, pode ser chamada no meio de
// dois valores. O to dos mapas e o until são assim.

fun main() {
    igual("2 elevado 10", 2 elevado 10, 1024)
}

infix fun Int.elevado(expoente: Int): Int {
    var resultado = 1
    repeat(expoente) { resultado *= this }
    return resultado
}
