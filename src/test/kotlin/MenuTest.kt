import kotlin.test.Test
import kotlin.test.assertContains

class MenuTest {

    @Test
    fun `menu repete ate escolher sair e recusa opcao invalida`() {
        val saida = noConsole("1\nabc\n9\n0\n") { main() }

        assertContains(saida, "Café")
        assertContains(saida, "Opção inválida")
        assertContains(saida, "Até logo!")
    }

    @Test
    fun `menu encerra sem travar quando a entrada acaba`() {
        noConsole("1\n") { main() }
    }
}
