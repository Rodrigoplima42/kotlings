// Exercício 56: Sem repetição
//
// Um conjunto não guarda o mesmo valor duas vezes: acrescentar algo que já está
// lá não faz nada. Existem setOf e mutableSetOf.
//
// Ana confirmou a presença duas vezes, mas é uma pessoa só.

fun main() {
    val convidados = mutableListOf("Ana", "Beto")
    convidados.add("Ana")

    igual("convidados.size", convidados.size, 2)
    igual("\"Ana\" in convidados", "Ana" in convidados, true)
}
