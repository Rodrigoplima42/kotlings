// Exercício 44: Pode não haver nada
//
// null quer dizer que não há valor. Em Kotlin, um tipo comum nunca aceita null.
// Para aceitar, ele leva um ? no fim.
//
//     var telefone: Int? = null

fun main() {
    var apelido: String? = null
    igual("apelido", apelido, null)

    apelido = "Bia"
    igual("apelido", apelido, "Bia")
}
