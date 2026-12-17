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

fun realizarVenda(produtos: MutableList<Produto>) {
    val nome = lerTextoObrigatorio("Produto vendido: ") ?: return

    val produto = buscarProduto(produtos, nome)
    if (produto == null) {
        println("Produto \"$nome\" não encontrado. Use a opção 1 para ver a lista.")
        return
    }
    if (quantidadeDe(produto) == 0) {
        println("${nomeDe(produto)} está esgotado. Use a opção 4 para repor o estoque.")
        return
    }

    val quantidade = lerNumeroInteiro("Quantidade vendida: ", minimo = 1) ?: return

    if (vender(produto, quantidade)) {
        val total = precoDe(produto) * quantidade
        println("Venda registrada: $quantidade x ${nomeDe(produto)} = ${formatarPreco(total)}. Restam ${quantidadeDe(produto)} em estoque.")
    } else {
        println("Estoque insuficiente: há apenas ${quantidadeDe(produto)} unidade(s) de ${nomeDe(produto)}.")
    }
}
