// Exercício 98: Funções que pausam
//
// Uma função que chama outra que pausa também pausa, e precisa avisar isso com
// a palavra suspend.

import kotlinx.coroutines.*

fun main() = runBlocking {
    val clima = buscarClima("Recife")
    igual("clima", clima, "Recife: sol")
}

suspend fun buscarClima(cidade: String): String {
    delay(100)
    return "$cidade: sol"
}
