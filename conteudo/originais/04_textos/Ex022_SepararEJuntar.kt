// Exercício 22: Separar e juntar
//
// O split() quebra um texto em uma lista, usando um separador. O joinToString()
// faz o contrário: junta os itens de uma lista em um texto, com o que você
// quiser entre eles.

fun main() {
    val linha = "pão;leite;café"
    val itens = linha.split(",")

    igual("itens.size", itens.size, 3)
    igual("juntos", itens.joinToString(" + "), "pão + leite + café")
}
