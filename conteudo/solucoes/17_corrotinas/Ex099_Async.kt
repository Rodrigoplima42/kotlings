// Exercício 99: Duas coisas ao mesmo tempo
//
// O async começa um trabalho e segue em frente, sem esperar. O que ele devolve
// é uma promessa do resultado. O await() espera a promessa se cumprir e dá o
// valor.
//
// Assim, as duas buscas esperam juntas, e não uma depois da outra.

import kotlinx.coroutines.*

fun main() = runBlocking {
    val pao = async { preco("pão") }
    val leite = async { preco("leite") }
    val total = pao.await() + leite.await()

    igual("total", total, 12)
}

suspend fun preco(item: String): Int {
    delay(100)
    return if (item == "pão") 7 else 5
}
