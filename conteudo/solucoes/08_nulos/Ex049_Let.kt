// Exercício 49: Fazer algo com o valor, se houver
//
// O let recebe um bloco e entrega a ele o valor, com o nome it. Junto com ?., o
// bloco só roda se houver valor:
//
//     val aviso = idade?.let { "tem $it anos" } ?: "idade desconhecida"

fun main() {
    igual("etiqueta(5)", etiqueta(5), "R$ 5")
    igual("etiqueta(null)", etiqueta(null), "sem preço")
}

fun etiqueta(preco: Int?): String {
    return preco?.let { "R$ $it" } ?: "sem preço"
}
