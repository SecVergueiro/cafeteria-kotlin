import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ProdutosTest {

    @Test
    fun `cafeteria comeca com os tres produtos do cardapio`() {
        val produtos = produtosIniciais()

        assertEquals(listOf("Café", "Pão de Queijo", "Bolo"), produtos.map { nomeDe(it) })
        assertEquals(listOf(4.50, 3.00, 6.00), produtos.map { precoDe(it) })
        assertEquals(listOf(10, 15, 8), produtos.map { quantidadeDe(it) })
    }

    @Test
    fun `cada chamada devolve uma lista nova`() {
        val primeira = produtosIniciais()
        primeira[0][QUANTIDADE] = 0

        assertEquals(10, quantidadeDe(produtosIniciais()[0]))
    }

    @Test
    fun `preco sai no formato brasileiro`() {
        assertEquals("R$ 4,50", formatarPreco(4.5))
        assertEquals("R$ 1.234,90", formatarPreco(1234.9))
        assertEquals("R$ 0,10", formatarPreco(0.1))
    }

    @Test
    fun `busca ignora maiusculas, acentos e espacos extras`() {
        val produtos = produtosIniciais()

        assertEquals("Pão de Queijo", buscarProduto(produtos, "pao de queijo")?.let { nomeDe(it) })
        assertEquals("Café", buscarProduto(produtos, "  CAFE ")?.let { nomeDe(it) })
        assertEquals("Pão de Queijo", buscarProduto(produtos, "Pão  de   Queijo")?.let { nomeDe(it) })
    }

    @Test
    fun `venda tira do estoque quando ha o suficiente`() {
        val bolo = criarProduto("Bolo", 6.0, 8)

        assertTrue(vender(bolo, 8))
        assertEquals(0, quantidadeDe(bolo))
    }

    @Test
    fun `venda maior que o estoque nao mexe no estoque`() {
        val bolo = criarProduto("Bolo", 6.0, 8)

        assertFalse(vender(bolo, 9))
        assertEquals(8, quantidadeDe(bolo))
    }

    @Test
    fun `reposicao soma ao estoque atual`() {
        val cafe = criarProduto("Café", 4.5, 10)

        repor(cafe, 5)

        assertEquals(15, quantidadeDe(cafe))
    }

    @Test
    fun `busca devolve null quando o produto nao existe`() {
        assertNull(buscarProduto(produtosIniciais(), "Suco"))
    }
}
