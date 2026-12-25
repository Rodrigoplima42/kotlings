// Exercício 70: Conferindo na criação
//
// O bloco init roda sempre que um objeto é criado. Dentro dele,
// require(condição) lança uma IllegalArgumentException se a condição for falsa.
// Assim, um objeto inválido nem chega a existir.
//
// Uma idade não pode ser negativa.

fun main() {
    igual("Idade(20).anos", Idade(20).anos, 20)
    lanca<IllegalArgumentException>("Idade(-1)") { Idade(-1) }
}

class Idade(val anos: Int) {
    init {
        require(anos >= 0)
    }
}
