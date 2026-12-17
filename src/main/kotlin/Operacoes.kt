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

fun adicionarProduto(produtos: MutableList<Produto>) {
    val nome = lerTextoObrigatorio("Nome do produto: ") ?: return

    val existente = buscarProduto(produtos, nome)
    if (existente != null) {
        println("Já existe um produto chamado ${nomeDe(existente)}. Para aumentar o estoque, use a opção 4.")
        return
    }

    val preco = lerPreco("Preço (ex.: 4,50): ") ?: return
    val quantidade = lerNumeroInteiro("Quantidade em estoque: ", minimo = 0) ?: return

    produtos.add(criarProduto(nome, preco, quantidade))
    println("$nome adicionado: ${formatarPreco(preco)}, $quantidade unidade(s) em estoque.")
}
