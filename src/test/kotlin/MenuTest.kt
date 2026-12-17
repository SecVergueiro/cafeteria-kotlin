import org.junit.jupiter.api.Timeout
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class MenuTest {

    @Test
    fun `menu repete ate escolher sair e recusa opcao invalida`() {
        val saida = noConsole("1\nabc\n9\n0\n") { main() }

        assertContains(saida, "Café")
        assertContains(saida, "Opção inválida")
        assertContains(saida, "Até logo!")
    }

    @Test
    fun `jornada completa do gerente pelo menu`() {
        val digitado = listOf(
            "2", "Brigadeiro", "2,50", "20",     // cadastra
            "3", "brigadeiro", "5",              // vende 5
            "3", "Bolo", "50",                   // tenta vender mais que o estoque
            "4", "Bolo", "2",                    // repõe
            "4", "Torta", "n",                   // não cadastra
            "1",                                 // lista
            "0",
        ).joinToString("\n", postfix = "\n")

        val saida = noConsole(digitado) { main() }

        assertContains(saida, "Brigadeiro adicionado: R$ 2,50, 20 unidade(s) em estoque.")
        assertContains(saida, "Venda registrada: 5 x Brigadeiro = R$ 12,50. Restam 15 em estoque.")
        assertContains(saida, "Estoque insuficiente: há apenas 8 unidade(s) de Bolo.")
        assertContains(saida, "Estoque de Bolo atualizado: 10 unidade(s).")
        assertContains(saida, "Nada foi alterado.")
        assertTrue(Regex("Brigadeiro\\s+R\\$ 2,50\\s+15").containsMatchIn(saida))
        assertTrue(Regex("Bolo\\s+R\\$ 6,00\\s+10").containsMatchIn(saida))
        assertFalse(saida.contains("Torta "))
        assertContains(saida, "Até logo!")
    }

    @Test
    @Timeout(5)
    fun `menu encerra sem travar quando a entrada acaba`() {
        val saida = noConsole("1\n") { main() }

        assertContains(saida, "Café")
        assertFalse(saida.contains("Opção inválida"))
    }
}
