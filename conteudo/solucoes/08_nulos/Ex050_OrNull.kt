// Exercício 50: Null em vez de queda
//
// O toInt() derruba o programa se o texto não for um número. Várias funções do
// Kotlin têm uma versão que devolve null quando não dá certo, com OrNull no fim
// do nome.

fun main() {
    igual("lerIdade(\"42\")", lerIdade("42"), 42)
    igual("lerIdade(\"quarenta\")", lerIdade("quarenta"), null)
}

fun lerIdade(texto: String): Int? {
    return texto.toIntOrNull()
}
