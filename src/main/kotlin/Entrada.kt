// Leitura do console. Devolve null quando a entrada acaba (Ctrl+D, Ctrl+Z ou fim de arquivo).
fun lerLinha(mensagem: String): String? {
    print(mensagem)
    return readlnOrNull()?.trim()
}
