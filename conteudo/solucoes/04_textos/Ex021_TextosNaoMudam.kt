// Exercício 21: O texto novo e o texto velho
//
// Um texto nunca é alterado. Funções como uppercase() e replace() devolvem um
// texto novo e deixam o antigo como estava. Se ninguém guarda o novo, ele se
// perde.

fun main() {
    var nome = "ana"
    nome = nome.uppercase()

    igual("nome", nome, "ANA")
}
