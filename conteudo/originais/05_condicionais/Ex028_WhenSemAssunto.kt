// Exercício 28: A ordem importa
//
// Sem nada entre parênteses, cada caso do when é uma condição completa. Vale a
// primeira que for verdadeira, e as de baixo nem são olhadas.

fun main() {
    val nota = 9
    val conceito = when {
        nota >= 6 -> "aprovado"
        nota >= 9 -> "ótimo"
        else -> "recuperação"
    }

    igual("conceito", conceito, "ótimo")
}
