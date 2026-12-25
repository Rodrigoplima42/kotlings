// Exercício 47: Confie em mim
//
// Com !!, você garante ao Kotlin que o valor não é null. Se for, o programa
// cai. Quase sempre há uma saída melhor.
//
// Para um texto que não existe, a resposta deve ser 0.

fun main() {
    igual("letras(\"sol\")", letras("sol"), 3)
    igual("letras(null)", letras(null), 0)
}

fun letras(texto: String?): Int {
    return texto?.length ?: 0
}
