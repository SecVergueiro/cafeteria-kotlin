fun listarProdutos(produtos: List<Produto>) {
    if (produtos.isEmpty()) {
        println("Nenhum produto cadastrado.")
        return
    }

    // As colunas crescem com o maior nome e o maior preço, para a tabela não desalinhar.
    val largNome = maxOf("Produto".length, produtos.maxOf { nomeDe(it).length })
    val largPreco = maxOf("Preço".length, produtos.maxOf { formatarPreco(precoDe(it)).length })

    println()
    println("%-${largNome}s  %${largPreco}s  %7s".format("Produto", "Preço", "Estoque"))
    for (produto in produtos) {
        val quantidade = quantidadeDe(produto)
        val aviso = if (quantidade == 0) "  (esgotado)" else ""
        println("%-${largNome}s  %${largPreco}s  %7d%s".format(nomeDe(produto), formatarPreco(precoDe(produto)), quantidade, aviso))
    }
}

// Quando vem da reposição, o nome já foi digitado e não é pedido de novo.
fun adicionarProduto(produtos: MutableList<Produto>, nomeInformado: String? = null) {
    val nome = nomeInformado ?: lerTextoObrigatorio("Nome do produto: ") ?: return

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

fun reporEstoque(produtos: MutableList<Produto>) {
    val nome = lerTextoObrigatorio("Produto a repor: ") ?: return

    val produto = buscarProduto(produtos, nome)
    if (produto != null) {
        val espaco = ESTOQUE_MAXIMO - quantidadeDe(produto)
        if (espaco == 0) {
            println("${nomeDe(produto)} já está no limite de $ESTOQUE_MAXIMO unidades.")
            return
        }
        val quantidade = lerNumeroInteiro("Quantidade a repor: ", minimo = 1, maximo = espaco) ?: return
        repor(produto, quantidade)
        println("Estoque de ${nomeDe(produto)} atualizado: ${quantidadeDe(produto)} unidade(s).")
        return
    }

    val resposta = lerLinha("Produto \"$nome\" não encontrado. Deseja adicioná-lo como novo produto? (s/n): ") ?: return
    if (resposta.lowercase() in listOf("s", "sim")) {
        adicionarProduto(produtos, nome)
    } else {
        println("Nada foi alterado.")
    }
}
