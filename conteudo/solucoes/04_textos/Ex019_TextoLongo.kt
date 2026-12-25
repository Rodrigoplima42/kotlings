// Exercício 19: Textos de várias linhas
//
// Três aspas começam um texto que pode ocupar várias linhas. Tudo o que está
// entre elas conta, inclusive os espaços do recuo e a primeira quebra de linha.
//
// O trimIndent() tira o recuo comum e as linhas vazias das pontas.

fun main() {
    val aviso = """
        Não corra.
        O chão está molhado.
    """.trimIndent()

    igual("aviso", aviso, "Não corra.\nO chão está molhado.")
}
