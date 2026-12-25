// Exercício 37: O que a função recebe
//
// Os parâmetros são valores que a função recebe de quem a chama. Ao contrário
// das variáveis, o tipo deles sempre precisa ser escrito.
//
// Saída esperada:
//   Ana tem 30 anos
//   Beto tem 25 anos

fun main() {
    apresentar("Ana", 30)
    apresentar("Beto", 25)
}

fun apresentar(nome: String, idade: Int) {
    println("$nome tem $idade anos")
}
