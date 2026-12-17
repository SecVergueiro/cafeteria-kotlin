import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals

class OperacoesTest {

    @Test
    fun `listagem mostra nome, preco e estoque de cada produto`() {
        val saida = noConsole { listarProdutos(produtosIniciais()) }

        assertContains(saida, "Café")
        assertContains(saida, "R$ 4,50")
        assertContains(saida, "Pão de Queijo")
        assertContains(saida, "15")
        assertContains(saida, "Bolo")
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
}
