// Exercício 46: Um valor reserva
//
// O ?: fica com o que está à esquerda, a não ser que seja null. Nesse caso,
// fica com o que está à direita.
//
//     val cidade = endereco ?: "sem endereço"
//
// Sem nome, a saudação deve ser para o visitante.

fun main() {
    igual("saudacao(\"Ana\")", saudacao("Ana"), "Olá, Ana")
    igual("saudacao(null)", saudacao(null), "Olá, visitante")
}

fun saudacao(nome: String?): String {
    val quem = nome ?: "visitante"
    return "Olá, $quem"
}
