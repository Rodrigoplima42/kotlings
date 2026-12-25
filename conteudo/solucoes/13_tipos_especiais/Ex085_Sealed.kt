// Exercício 85: Uma família fechada
//
// Um enum tem valores fixos. Quando cada opção guarda dados próprios, use uma
// sealed interface: só as classes deste mesmo código podem fazer parte dela, e
// o when também sabe se todas foram cobertas.
//
// Para perguntar pelo tipo dentro de um when, use is.

sealed interface Resposta
data class Sucesso(val dados: String) : Resposta
data class Falha(val codigo: Int) : Resposta

fun main() {
    igual("mostrar(Sucesso(\"ok\"))", mostrar(Sucesso("ok")), "recebido: ok")
    igual("mostrar(Falha(404))", mostrar(Falha(404)), "erro 404")
}

fun mostrar(r: Resposta): String = when (r) {
    is Sucesso -> "recebido: ${r.dados}"
    is Falha -> "erro ${r.codigo}"
}
