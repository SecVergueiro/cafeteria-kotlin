import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class EntradaTest {

    @Test
    fun `preco aceita virgula, ponto e o simbolo do real`() {
        assertEquals(4.5, converterPreco("4,50"))
        assertEquals(4.5, converterPreco("4.50"))
        assertEquals(4.5, converterPreco("R$ 4,50"))
        assertEquals(7.0, converterPreco("7"))
    }

    @Test
    fun `preco recusa texto, zero e negativo`() {
        assertNull(converterPreco("abc"))
        assertNull(converterPreco(""))
        assertNull(converterPreco("0"))
        assertNull(converterPreco("-3,00"))
        assertNull(converterPreco("NaN"))
        assertNull(converterPreco("Infinity"))
    }

    @Test
    fun `numero inteiro pede de novo ate ser valido`() {
        var lido: Int? = null
        val saida = noConsole("dez\n-1\n3\n") { lido = lerNumeroInteiro("Quantidade: ", minimo = 0) }

        assertEquals(3, lido)
        assertEquals(2, Regex("Digite um número inteiro a partir de 0.").findAll(saida).count())
    }
}
