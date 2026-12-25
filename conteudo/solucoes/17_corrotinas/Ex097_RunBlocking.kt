// Exercício 97: Entrando no mundo das pausas
//
// Uma corrotina é um trabalho que pode pausar sem travar o programa. Funções
// que pausam, como delay, só podem ser chamadas de dentro de uma. O runBlocking
// cria a primeira e espera que ela termine:
//
//     fun main() = runBlocking {
//         ...
//     }
//
// O delay(100) espera 100 milissegundos.
//
// Saída esperada:
//   Preparando...
//   Pronto!

import kotlinx.coroutines.*

fun main() = runBlocking {
    println("Preparando...")
    delay(100)
    println("Pronto!")
}
