// Exercício 74: Da classe, e não de um objeto
//
// O que está no companion object pertence à classe inteira, e é usado pelo nome
// dela, sem precisar de um objeto:
//
//     class Dado {
//         companion object {
//             const val LADOS = 6
//         }
//     }
//
// O const val é para valores fixos, conhecidos antes de o programa rodar.

fun main() {
    val agua = Temperatura.deFahrenheit(212)

    igual("agua.celsius", agua.celsius, 100)
}

class Temperatura(val celsius: Int) {
    companion object {
        fun deFahrenheit(f: Int) = Temperatura((f - 32) * 5 / 9)
    }
}
