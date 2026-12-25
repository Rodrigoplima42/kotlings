// Exercício 65: Juntando tudo em um valor
//
// O fold percorre a lista carregando um valor. Ele começa com o que está entre
// parênteses e, a cada item, vira o resultado do bloco.
//
//     numeros.fold(0) { soma, n -> soma + n }
//
// Aqui, queremos multiplicar todos os números.

fun main() {
    val numeros = listOf(2, 3, 4)
    val produto = numeros.fold(0) { total, n -> total * n }

    igual("produto", produto, 24)
}
