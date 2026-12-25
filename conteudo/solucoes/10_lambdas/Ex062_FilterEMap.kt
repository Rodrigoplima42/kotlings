// Exercício 62: Escolher e transformar
//
// O filter fica só com os itens que cumprem uma condição. O map transforma cada
// item. Um pode ser chamado logo depois do outro.
//
// Queremos o quadrado dos números pares, e só deles.

fun main() {
    val numeros = listOf(1, 2, 3, 4)
    val quadrados = numeros.filter { it % 2 == 0 }.map { it * it }

    igual("quadrados", quadrados, listOf(4, 16))
}
