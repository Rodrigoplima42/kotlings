// Exercício 23: Se
//
// O if só executa o bloco se a condição for verdadeira. A condição fica entre
// parênteses, e o bloco entre chaves.

fun main() {
    val temperatura = 38
    var aviso = "tudo bem"

    if (temperatura > 37) {
        aviso = "febre"
    }

    igual("aviso", aviso, "febre")
}
