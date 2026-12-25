// Exercício 41: Dizendo o nome
//
// Dois números seguidos são fáceis de trocar. Ao chamar uma função, você pode
// escrever o nome de cada parâmetro, e aí a ordem não importa:
//
//     enviar(para = "Bia", de = "Ana")
//
// São 2 pessoas, por 5 noites. Conserte a chamada sem mexer na função.

fun main() {
    val reserva = reservar(noites = 5, pessoas = 2)

    igual("reserva", reserva, "2 pessoas por 5 noites")
}

fun reservar(pessoas: Int, noites: Int): String {
    return "$pessoas pessoas por $noites noites"
}
