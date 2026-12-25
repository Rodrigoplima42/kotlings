// Exercício 88: Uma propriedade nova
//
// Também dá para acrescentar propriedades a um tipo. Como não há onde guardar
// um valor novo dentro dele, a propriedade precisa ser calculada a cada
// leitura, com get().
//
// O count { condição } conta quantas letras a cumprem.

fun main() {
    igual("\"banana\".vogais", "banana".vogais, 3)
}

val String.vogais: Int
    get() = count { it in "aeiou" }
