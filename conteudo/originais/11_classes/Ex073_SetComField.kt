// Exercício 73: Mexendo no valor antes de guardar
//
// O set roda toda vez que alguém muda a propriedade. Dentro dele, field é o
// lugar onde o valor fica guardado. Usar o nome da própria propriedade ali
// chama o set de novo, e de novo...
//
// O coerceIn(0, 10) traz o número para dentro da faixa de 0 a 10.

fun main() {
    val som = Som()
    som.volume = 7
    igual("som.volume", som.volume, 7)

    som.volume = 99
    igual("som.volume", som.volume, 10)
}

class Som {
    var volume = 5
        set(value) {
            volume = value.coerceIn(0, 10)
        }
}
