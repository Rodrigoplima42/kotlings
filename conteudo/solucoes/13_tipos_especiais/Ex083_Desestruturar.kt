// Exercício 83: Um objeto em várias partes
//
// Uma data class pode ser separada nas suas partes, com os nomes entre
// parênteses:
//
//     val (rua, numero) = endereco
//
// O que vale é a ordem em que as propriedades foram declaradas na classe, e não
// o nome que você dá.

fun main() {
    val (nome, idade) = Pessoa("Ana", 30)

    igual("nome", nome, "Ana")
    igual("idade", idade, 30)
}

data class Pessoa(val nome: String, val idade: Int)
