// Exercício 30: Para cada um
//
// O for repete um bloco para cada item de uma faixa ou de uma lista. Não existe
// em Kotlin o for com três partes separadas por ponto e vírgula.
//
//     for (letra in "sol") println(letra)
//
// Saída esperada:
//   volta 1
//   volta 2
//   volta 3

fun main() {
    for (i in 1..3) {
        println("volta $i")
    }
}
