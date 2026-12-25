// Exercício 84: Uma lista fechada de opções
//
// Um enum é um tipo que só tem alguns valores possíveis, todos com nome. Como o
// Kotlin sabe quais são, um when que cubra todos não precisa de else. E, se um
// ficar de fora, ele avisa.
//
// No amarelo, a ação é "atenção". Não use else.

enum class Sinal { VERDE, AMARELO, VERMELHO }

fun main() {
    igual("acao(Sinal.VERDE)", acao(Sinal.VERDE), "siga")
    igual("acao(Sinal.AMARELO)", acao(Sinal.AMARELO), "atenção")
}

fun acao(sinal: Sinal): String = when (sinal) {
    Sinal.VERDE -> "siga"
    Sinal.AMARELO -> "atenção"
    Sinal.VERMELHO -> "pare"
}
