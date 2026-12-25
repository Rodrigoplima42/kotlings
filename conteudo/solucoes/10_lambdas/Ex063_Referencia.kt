// Exercício 63: Uma função que já existe
//
// Quando já existe uma função que faz o que você quer, não é preciso escrever
// uma lambda. Com :: antes do nome, você fala da função em si, sem chamá-la.

fun main() {
    val numeros = listOf(1, 2, 3, 4)
    val pares = numeros.filter(::ehPar)

    igual("pares", pares, listOf(2, 4))
}

fun ehPar(n: Int): Boolean = n % 2 == 0
