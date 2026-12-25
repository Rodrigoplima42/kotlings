// Exercício 29: Nenhum caso de fora
//
// Quando o when é usado como valor, ele precisa ter resposta para qualquer
// coisa que apareça. Para uma letra que não esteja na lista, a resposta é
// "desconhecida".

fun main() {
    val letra = 'x'
    val cor = when (letra) {
        'r' -> "vermelho"
        'g' -> "verde"
        'b' -> "azul"
        else -> "desconhecida"
    }

    igual("cor", cor, "desconhecida")
}
