fun main() {
    val produtos = produtosIniciais()
    var opcao: Int?

    println("=== Cafeteria Kotlin ===")
    do {
        mostrarMenu()
        val entrada = lerLinha("Escolha uma opção: ") ?: break
        opcao = entrada.toIntOrNull()

        when (opcao) {
            1 -> listarProdutos(produtos)
            2 -> adicionarProduto(produtos)
            3 -> realizarVenda(produtos)
            4 -> println("Ainda não implementado.")
            0 -> println("Até logo!")
            else -> println("Opção inválida. Digite um número de 0 a 4.")
        }
    } while (opcao != 0)
}

fun mostrarMenu() {
    println()
    println("1 - Listar produtos")
    println("2 - Adicionar novo produto")
    println("3 - Realizar venda")
    println("4 - Repor estoque de produto existente")
    println("0 - Sair")
}
