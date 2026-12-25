// Exercício 87: Uma função nova em um tipo que já existe
//
// Você pode acrescentar funções a qualquer tipo, até aos do próprio Kotlin. O
// tipo vem antes do nome, com um ponto:
//
//     fun Int.dobro() = this * 2
//
// Dentro dela, this é o valor em que a função foi chamada, e pode ficar
// subentendido.

fun main() {
    igual("\"oi\".gritar()", "oi".gritar(), "OI!")
}

fun String.gritar() = uppercase() + "!"
