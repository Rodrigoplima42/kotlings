// Exercício 68: O que o objeto guarda
//
// O construtor fica logo depois do nome da classe. Um parâmetro com val ou var
// antes vira uma propriedade, guardada no objeto. Sem nada antes, ele só existe
// enquanto o objeto é criado.

fun main() {
    val livro = Livro("Dom Casmurro", 256)

    igual("livro.titulo", livro.titulo, "Dom Casmurro")
    igual("livro.paginas", livro.paginas, 256)
}

class Livro(val titulo: String, val paginas: Int)
