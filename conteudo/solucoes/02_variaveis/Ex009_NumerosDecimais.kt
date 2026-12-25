// Exercício 9: Inteiro não vira decimal sozinho
//
// Em Kotlin, 5 é um Int e 5.0 é um Double. São tipos diferentes, e um não vira
// o outro sem você pedir, nem quando parece óbvio.
//
// Mantenha o tipo Double.

fun main() {
    val preco: Double = 5.0
    val desconto = 0.5

    igual("preco - desconto", preco - desconto, 4.5)
}
