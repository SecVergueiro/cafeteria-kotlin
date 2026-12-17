fun listarProdutos(produtos: List<Produto>) {
    if (produtos.isEmpty()) {
        println("Nenhum produto cadastrado.")
        return
    }

    println()
    println("%-20s %10s %8s".format("Produto", "Preço", "Estoque"))
    for (produto in produtos) {
        val quantidade = quantidadeDe(produto)
        val aviso = if (quantidade == 0) "  (esgotado)" else ""
        println("%-20s %10s %8d%s".format(nomeDe(produto), formatarPreco(precoDe(produto)), quantidade, aviso))
    }
}
