// Exercício 40: O que vale quando ninguém diz
//
// Um parâmetro pode ter um valor padrão, usado quando quem chama não passa
// nada:
//
//     fun saudar(nome: String = "visitante")
//
// Um café vem com açúcar, a não ser que alguém peça sem.

fun main() {
    igual("cafe(\"grande\")", cafe("grande"), "grande, com açúcar")
    igual("cafe(\"pequeno\", false)", cafe("pequeno", false), "pequeno, sem açúcar")
}

fun cafe(tamanho: String, acucar: Boolean = true): String {
    return if (acucar) "$tamanho, com açúcar" else "$tamanho, sem açúcar"
}
