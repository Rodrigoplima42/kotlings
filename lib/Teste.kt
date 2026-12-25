import kotlin.math.abs
import kotlin.system.exitProcess

// Verificações usadas pelos exercícios. A primeira que falha encerra o programa.

/** Passa se o valor obtido for igual ao esperado. */
fun igual(descricao: String, obtido: Any?, esperado: Any?) {
    if (saoIguais(obtido, esperado)) passou(descricao)
    else falhou(descricao, mostrar(esperado), mostrar(obtido))
}

/** Passa se a ação lançar uma exceção do tipo indicado. */
inline fun <reified T : Throwable> lanca(descricao: String, acao: () -> Unit) {
    val tipo = T::class.java.simpleName
    val lancada = try {
        acao()
        null
    } catch (e: Throwable) {
        e
    }
    when (lancada) {
        is T -> passou(descricao)
        null -> falhou(descricao, "lançar $tipo", "nenhuma exceção")
        else -> falhou(descricao, "lançar $tipo", "lançou $lancada")
    }
}

private fun saoIguais(a: Any?, b: Any?): Boolean = when {
    a is Double && b is Double -> a == b || abs(a - b) < 1e-9
    a is Array<*> && b is Array<*> -> a.contentDeepEquals(b)
    a is IntArray && b is IntArray -> a.contentEquals(b)
    else -> a == b
}

private fun mostrar(valor: Any?): String = when (valor) {
    is String -> "\"" + valor.replace("\n", "\\n") + "\""
    is Char -> "'$valor'"
    is Long -> "${valor}L"
    is Array<*> -> valor.contentDeepToString()
    is IntArray -> valor.contentToString()
    is Function<*> -> "uma função"
    else -> valor.toString()
}

@PublishedApi
internal fun passou(descricao: String) = println("✓ $descricao")

@PublishedApi
internal fun falhou(descricao: String, esperado: String, obtido: String): Nothing {
    println("✗ $descricao")
    println("    esperado: $esperado")
    println("    obtido:   $obtido")
    exitProcess(1)
}
