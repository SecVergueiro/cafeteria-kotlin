import kotlin.test.Test
import kotlin.test.assertEquals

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
}
