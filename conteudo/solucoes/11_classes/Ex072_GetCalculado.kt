// Exercício 72: Um valor calculado na hora
//
// Uma propriedade com valor inicial faz a conta uma vez, quando o objeto nasce.
// Com get(), a conta é refeita a cada leitura:
//
//     val cheio: Boolean
//         get() = itens == limite

fun main() {
    val sala = Sala(3, 4)
    igual("sala.area", sala.area, 12)

    sala.largura = 10
    igual("sala.area", sala.area, 40)
}

class Sala(var largura: Int, var altura: Int) {
    val area: Int
        get() = largura * altura
}
