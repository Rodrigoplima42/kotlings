// Exercício 24: Um if que dá um valor
//
// Em Kotlin, o if também pode ser usado como valor, e por isso não existe o
// operador de ? e : de outras linguagens.
//
//     val aviso = if (chove) "leve guarda-chuva" else "sem chuva"
//
// Se é um valor, precisa haver resposta para os dois lados.

fun main() {
    val a = 7
    val b = 12
    val maior = if (a > b) a else b

    igual("maior", maior, 12)
}
