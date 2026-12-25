// Exercício 26: Uma escolha entre várias
//
// O when compara um valor com cada caso, de cima para baixo, e fica com o
// primeiro que servir. O else pega o que sobrou. Vários valores podem dividir o
// mesmo caso, separados por vírgula.
//
// O dia 1 é o domingo, e o 7 é o sábado.

fun main() {
    val dia = 7
    val tipo = when (dia) {
        1 || 7 -> "fim de semana"
        else -> "dia útil"
    }

    igual("tipo", tipo, "fim de semana")
}
