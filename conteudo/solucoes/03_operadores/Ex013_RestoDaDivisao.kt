// Exercício 13: O que sobra
//
// O sinal % dá o resto de uma divisão inteira: 17 % 5 é 2, porque 17 tem três
// vezes o 5 e sobram 2.
//
// Um filme tem 135 minutos: 2 horas e quantos minutos?

fun main() {
    val duracao = 135
    val horas = duracao / 60
    val minutos = duracao % 60

    igual("horas", horas, 2)
    igual("minutos", minutos, 15)
}
