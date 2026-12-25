// Exercício 79: De que tipo é?
//
// Any é o tipo de que todos os outros descendem: ali cabe qualquer coisa. O as
// força a conversão para um tipo e derruba o programa se não der. O is só
// pergunta, e depois dele o Kotlin já trata o valor como daquele tipo.
//
// O que não for texto tem tamanho 0.

fun main() {
    igual("tamanho(\"sol\")", tamanho("sol"), 3)
    igual("tamanho(42)", tamanho(42), 0)
}

fun tamanho(x: Any): Int {
    val texto = x as String
    return texto.length
}
