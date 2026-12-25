// Exercício 45: Só se houver
//
// Com um ponto comum, o Kotlin não deixa usar um valor que pode ser null. Com
// ?., a chamada só acontece se houver valor. Se não houver, o resultado é null.

fun main() {
    igual("letras(\"sol\")", letras("sol"), 3)
    igual("letras(null)", letras(null), null)
}

fun letras(texto: String?): Int? {
    return texto?.length
}
