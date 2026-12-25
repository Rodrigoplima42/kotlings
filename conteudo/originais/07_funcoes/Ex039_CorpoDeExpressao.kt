// Exercício 39: A função de uma linha
//
// Se a função só devolve uma conta, dá para trocar as chaves e o return por um
// sinal de igual:
//
//     fun dobro(n: Int) = n * 2
//
// Com o igual e também as chaves, o sentido é outro: a função passa a devolver
// um bloco de código, e não a conta.

fun main() {
    igual("area(3, 4)", area(3, 4), 12)
}

fun area(largura: Int, altura: Int) = { largura * altura }
