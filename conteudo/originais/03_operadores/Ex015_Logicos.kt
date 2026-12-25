// Exercício 15: E, ou, não
//
// && quer dizer "e": os dois lados precisam ser verdadeiros. || quer dizer
// "ou": basta um. O ! inverte.
//
// Para entrar, é preciso ter 18 anos e também um ingresso.

fun main() {
    val idade = 20
    val temIngresso = false
    val podeEntrar = idade >= 18 || temIngresso

    igual("podeEntrar", podeEntrar, false)
}
