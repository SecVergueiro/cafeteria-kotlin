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
    fun `preco entende o separador de milhar brasileiro`() {
        assertEquals(1000.0, converterPreco("1.000"))
        assertEquals(1234.9, converterPreco("1.234,90"))
        assertEquals(1234567.0, converterPreco("R$ 1.234.567,00"))
    }

    @Test
    fun `preco recusa mais de duas casas e notacao de programador`() {
        assertNull(converterPreco("4,555"))
        assertNull(converterPreco("0,001"))
        assertNull(converterPreco("1e3"))
        assertNull(converterPreco("4d"))
        assertNull(converterPreco("0x1p3"))
        assertNull(converterPreco("1.23.4"))
    }

    @Test
    fun `numero inteiro pede de novo ate ser valido`() {
        var lido: Int? = null
        val saida = noConsole("dez\n-1\n3\n") { lido = lerNumeroInteiro("Quantidade: ", minimo = 0) }

        assertEquals(3, lido)
        assertEquals(2, Regex("Digite um número inteiro de 0 a 100000.").findAll(saida).count())
    }

    @Test
    fun `numero inteiro recusa acima do maximo e numero gigante`() {
        var lido: Int? = null
        val saida = noConsole("2147483647\n99999999999\n10\n") { lido = lerNumeroInteiro("Qtd: ", minimo = 1, maximo = 50) }

        assertEquals(10, lido)
        assertEquals(2, Regex("Digite um número inteiro de 1 a 50.").findAll(saida).count())
    }
}
