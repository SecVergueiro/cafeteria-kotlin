import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class OperacoesTest {

    @Test
    fun `listagem mostra nome, preco e estoque de cada produto`() {
        val saida = noConsole { listarProdutos(produtosIniciais()) }

        assertTrue(Regex("Café\\s+R\\$ 4,50\\s+10\n").containsMatchIn(saida))
        assertTrue(Regex("Pão de Queijo\\s+R\\$ 3,00\\s+15\n").containsMatchIn(saida))
        assertTrue(Regex("Bolo\\s+R\\$ 6,00\\s+8\n").containsMatchIn(saida))
    }

    @Test
    fun `colunas continuam alinhadas com nome e preco longos`() {
        val produtos = produtosIniciais()
        produtos.add(criarProduto("Croissant de chocolate belga", 1000.0, 5))

        val linhas = noConsole { listarProdutos(produtos) }.lines().filter { it.isNotBlank() }

        // O estoque fica alinhado à direita, então toda linha (cabeçalho incluso) tem o mesmo tamanho.
        assertEquals(1, linhas.map { it.length }.toSet().size, "tabela desalinhada:\n${linhas.joinToString("\n")}")
    }

    @Test
    fun `reposicao nao passa do limite de estoque`() {
        val produtos = produtosIniciais()

        val saida = noConsole("Café\n2147483647\n99990\n") { reporEstoque(produtos) }

        assertContains(saida, "Digite um número inteiro de 1 a 99990.")
        assertEquals(ESTOQUE_MAXIMO, quantidadeDe(produtos[0]))

        val cheio = noConsole("Café\n") { reporEstoque(produtos) }
        assertContains(cheio, "Café já está no limite de 100000 unidades.")
    }

    @Test
    fun `listagem marca produto esgotado`() {
        val produtos = mutableListOf(criarProduto("Suco", 7.0, 0))

        val saida = noConsole { listarProdutos(produtos) }

        assertContains(saida, "(esgotado)")
    }

    @Test
    fun `listagem avisa quando nao ha produtos`() {
        val saida = noConsole { listarProdutos(emptyList()) }

        assertContains(saida, "Nenhum produto cadastrado.")
    }

    @Test
    fun `adiciona produto novo no fim da lista`() {
        val produtos = produtosIniciais()

        val saida = noConsole("Suco de Laranja\n7,50\n12\n") { adicionarProduto(produtos) }

        assertEquals(4, produtos.size)
        val suco = produtos.last()
        assertEquals("Suco de Laranja", nomeDe(suco))
        assertEquals(7.5, precoDe(suco))
        assertEquals(12, quantidadeDe(suco))
        assertContains(saida, "Suco de Laranja adicionado: R$ 7,50, 12 unidade(s)")
    }

    @Test
    fun `nao adiciona produto com nome repetido`() {
        val produtos = produtosIniciais()

        val saida = noConsole("cafe\n") { adicionarProduto(produtos) }

        assertEquals(3, produtos.size)
        assertContains(saida, "Já existe um produto chamado Café")
    }

    @Test
    fun `pede de novo nome em branco e preco invalido`() {
        val produtos = produtosIniciais()

        val saida = noConsole("\nTorta\nabc\n0\n9,90\n0\n") { adicionarProduto(produtos) }

        assertContains(saida, "Esse campo não pode ficar em branco.")
        assertContains(saida, "Preço inválido")
        assertEquals(9.9, precoDe(produtos.last()))
        assertEquals(0, quantidadeDe(produtos.last()))
    }

    @Test
    fun `cancela sem adicionar quando a entrada acaba no meio`() {
        val produtos = produtosIniciais()

        noConsole("Torta\n") { adicionarProduto(produtos) }

        assertEquals(3, produtos.size)
    }

    @Test
    fun `venda desconta do estoque e mostra o total`() {
        val produtos = produtosIniciais()

        val saida = noConsole("pao de queijo\n4\n") { realizarVenda(produtos) }

        assertEquals(11, quantidadeDe(buscarProduto(produtos, "Pão de Queijo")!!))
        assertContains(saida, "Venda registrada: 4 x Pão de Queijo = R$ 12,00. Restam 11 em estoque.")
    }

    @Test
    fun `venda com estoque insuficiente nao desconta`() {
        val produtos = produtosIniciais()

        val saida = noConsole("Bolo\n9\n") { realizarVenda(produtos) }

        assertEquals(8, quantidadeDe(buscarProduto(produtos, "Bolo")!!))
        assertContains(saida, "Estoque insuficiente: há apenas 8 unidade(s) de Bolo.")
    }

    @Test
    fun `venda de produto inexistente avisa`() {
        val saida = noConsole("Suco\n") { realizarVenda(produtosIniciais()) }

        assertContains(saida, "Produto \"Suco\" não encontrado.")
    }

    @Test
    fun `venda de produto esgotado avisa antes de pedir a quantidade`() {
        val produtos = mutableListOf(criarProduto("Torta", 9.9, 0))

        val saida = noConsole("Torta\n") { realizarVenda(produtos) }

        assertContains(saida, "Torta está esgotado.")
        assertFalse(saida.contains("Quantidade vendida"))
    }

    @Test
    fun `venda pede de novo quantidade zero ou invalida`() {
        val produtos = produtosIniciais()

        val saida = noConsole("Café\n0\nduas\n2\n") { realizarVenda(produtos) }

        assertContains(saida, "Digite um número inteiro de 1 a 100000.")
        assertEquals(8, quantidadeDe(produtos[0]))
    }

    @Test
    fun `reposicao soma ao estoque do produto existente`() {
        val produtos = produtosIniciais()

        val saida = noConsole("BOLO\n12\n") { reporEstoque(produtos) }

        assertEquals(20, quantidadeDe(buscarProduto(produtos, "Bolo")!!))
        assertContains(saida, "Estoque de Bolo atualizado: 20 unidade(s).")
    }

    @Test
    fun `reposicao de produto inexistente oferece cadastrar sem pedir o nome de novo`() {
        val produtos = produtosIniciais()

        val saida = noConsole("Croissant\ns\n8,00\n6\n") { reporEstoque(produtos) }

        assertEquals(4, produtos.size)
        assertEquals("Croissant", nomeDe(produtos.last()))
        assertEquals(6, quantidadeDe(produtos.last()))
        assertFalse(saida.contains("Nome do produto:"))
    }

    @Test
    fun `reposicao de produto inexistente nao cadastra quando a resposta e nao`() {
        val produtos = produtosIniciais()

        val saida = noConsole("Croissant\nn\n") { reporEstoque(produtos) }

        assertEquals(3, produtos.size)
        assertContains(saida, "Nada foi alterado.")
    }
}
