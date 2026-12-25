// Exercício 3: O que o compilador não lê
//
// Com //, o resto da linha é um comentário. Com /*, o comentário vai até o */,
// mesmo que ele esteja várias linhas abaixo. Em Kotlin, um comentário pode ter
// outro dentro, e cada /* precisa do seu próprio */.
//
// Aqui, um comentário engoliu o programa.
//
// Saída esperada:
//   Oi!
//   Tchau!

fun main() {
    /* Primeiro, uma saudação. */
    println("Oi!")

    /* Depois, uma despedida. */
    println("Tchau!")
}
