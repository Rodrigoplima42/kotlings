// Exercício 59: Uma função sem nome
//
// Uma lambda é uma função escrita como valor, entre chaves. Antes da seta vêm
// os parâmetros, e depois dela, o que é feito. A última linha é o que ela
// devolve.
//
//     val somar = { a: Int, b: Int -> a + b }

fun main() {
    val dobro = { n: Int -> n * 2 }

    igual("dobro(4)", dobro(4), 8)
}
