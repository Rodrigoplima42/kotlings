// Exercício 93: O tipo que não se perde
//
// Com o programa rodando, o T de uma função genérica já foi esquecido, e por
// isso não dá para perguntar x is T. Em uma função inline, o Kotlin copia o
// corpo para o lugar da chamada, e aí o tipo pode ser mantido, com reified
// antes dele.

fun main() {
    val coisas = listOf(1, "dois", 3.0, "quatro")

    igual("primeiro<String>(coisas)", primeiro<String>(coisas), "dois")
    igual("primeiro<Double>(coisas)", primeiro<Double>(coisas), 3.0)
    igual("primeiro<Char>(coisas)", primeiro<Char>(coisas), null)
}

inline fun <reified T> primeiro(itens: List<Any>): T? {
    for (x in itens) {
        if (x is T) return x
    }
    return null
}
