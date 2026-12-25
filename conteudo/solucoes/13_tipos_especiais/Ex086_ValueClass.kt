// Exercício 86: Um número com significado
//
// Um Double pode ser metros, pés ou reais, e misturá-los é um erro fácil. Uma
// value class embrulha um valor e lhe dá um tipo próprio, quase sem custo. O
// Kotlin da JVM pede a anotação @JvmInline antes dela.
//
// A altura está em pés. Converta com a função que já existe.

@JvmInline
value class Metros(val valor: Double)

@JvmInline
value class Pes(val valor: Double) {
    fun emMetros() = Metros(valor * 0.3048)
}

fun main() {
    val altura = Pes(1000.0)
    igual("painel(altura)", painel(altura.emMetros()), "304.8 m")
}

fun painel(altura: Metros) = "${altura.valor} m"
