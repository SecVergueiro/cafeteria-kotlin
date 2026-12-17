import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.PrintStream

// Roda o bloco com o texto dado como se fosse digitado e devolve tudo o que foi impresso.
fun noConsole(digitado: String = "", bloco: () -> Unit): String {
    val entradaOriginal = System.`in`
    val saidaOriginal = System.out
    val saida = ByteArrayOutputStream()
    try {
        System.setIn(ByteArrayInputStream(digitado.toByteArray(Charsets.UTF_8)))
        System.setOut(PrintStream(saida, true, Charsets.UTF_8))
        bloco()
    } finally {
        System.setIn(entradaOriginal)
        System.setOut(saidaOriginal)
    }
    return saida.toString(Charsets.UTF_8).replace("\r\n", "\n")
}
