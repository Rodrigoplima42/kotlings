// Exercício 18: Uma conta dentro do texto
//
// Com $n, só o nome é trocado, e o resto continua sendo texto. Para uma conta
// ou uma chamada, é preciso cercar tudo com chaves: ${...}

fun main() {
    val n = 21
    val frase = "O dobro de $n é ${n * 2}"

    igual("frase", frase, "O dobro de 21 é 42")
}
