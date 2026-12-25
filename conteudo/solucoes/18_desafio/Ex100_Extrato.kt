// Exercício 100: Desafio: o extrato do banco
//
// Agora sem um erro para achar: são três funções para escrever, no lugar de
// cada TODO(), que é como o Kotlin marca o que ainda falta fazer.
//
// ler: recebe uma linha como "entrada;salário;3000" e devolve um Lancamento. Se
// a linha não tiver três partes, se o valor não for um número ou se o tipo não
// for entrada nem saída, devolve null.
//
// saldo: soma as entradas e tira as saídas.
//
// maiorGasto: a descrição da maior saída, ou null se não houver nenhuma.

sealed interface Lancamento
data class Entrada(val descricao: String, val valor: Int) : Lancamento
data class Saida(val descricao: String, val valor: Int) : Lancamento

fun main() {
    val texto = """
        entrada;salário;3000
        saída;aluguel;1200
        linha estragada
        saída;mercado;oitocentos
        presente;tia;50
        saída;mercado;800
    """.trimIndent()

    val extrato = texto.lines().mapNotNull { ler(it) }

    igual("ler(\"saída;pão;7\")", ler("saída;pão;7"), Saida("pão", 7))
    igual("ler(\"linha estragada\")", ler("linha estragada"), null)
    igual("extrato.size", extrato.size, 3)
    igual("saldo(extrato)", saldo(extrato), 1000)
    igual("maiorGasto(extrato)", maiorGasto(extrato), "aluguel")
    igual("maiorGasto(emptyList())", maiorGasto(emptyList()), null)
}

fun ler(linha: String): Lancamento? {
    val partes = linha.split(";")
    if (partes.size != 3) return null
    val (tipo, descricao, texto) = partes
    val valor = texto.toIntOrNull() ?: return null
    return when (tipo) {
        "entrada" -> Entrada(descricao, valor)
        "saída" -> Saida(descricao, valor)
        else -> null
    }
}

fun saldo(extrato: List<Lancamento>): Int {
    return extrato.sumOf {
        when (it) {
            is Entrada -> it.valor
            is Saida -> -it.valor
        }
    }
}

fun maiorGasto(extrato: List<Lancamento>): String? {
    return extrato.filterIsInstance<Saida>().maxByOrNull { it.valor }?.descricao
}
