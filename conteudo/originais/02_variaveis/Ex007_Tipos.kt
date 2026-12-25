// Exercício 7: Todo valor tem um tipo
//
// Int é o tipo dos números inteiros, String o dos textos, Double o dos números
// com vírgula e Boolean o de verdadeiro ou falso. O tipo pode ser escrito
// depois do nome:
//
//     val cidade: String = "Recife"
//
// Mantenha o tipo escrito e conserte o valor.

fun main() {
    val idade: Int = "30"

    igual("idade + 1", idade + 1, 31)
}
