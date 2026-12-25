// Exercício 66: Só o que for preciso
//
// Uma sequência calcula um item de cada vez, e só quando alguém pede. Por isso
// ela pode não ter fim. O generateSequence começa com um valor e calcula cada
// próximo a partir do anterior.
//
// O takeWhile { condição } corta a sequência no primeiro item que não a cumpre.
// Pegue só as potências de 2 menores do que 100.

fun main() {
    val potencias = generateSequence(1) { it * 2 }
        .takeWhile { it < 100 }
        .toList()

    igual("potencias", potencias, listOf(1, 2, 4, 8, 16, 32, 64))
}
