// Exercício 96: Fechar, aconteça o que acontecer
//
// Arquivos e conexões precisam ser fechados, mesmo que algo dê errado no meio.
// O use entrega o objeto a um bloco, com o nome it, e chama close() no fim, com
// ou sem erro.
//
//     arquivo.use { it.escrever("oi") }

val diario = mutableListOf<String>()

fun main() {
    try {
        val torneira = Torneira()
        torneira.encher()
        torneira.close()
    } catch (e: IllegalStateException) {
        diario.add("avisei")
    }

    igual("diario", diario, listOf("encheu", "fechou", "avisei"))
}

class Torneira : AutoCloseable {
    fun encher() {
        diario.add("encheu")
        error("transbordou")
    }

    override fun close() {
        diario.add("fechou")
    }
}
