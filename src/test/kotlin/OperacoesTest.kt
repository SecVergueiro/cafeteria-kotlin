import kotlin.test.Test
import kotlin.test.assertContains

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
}
