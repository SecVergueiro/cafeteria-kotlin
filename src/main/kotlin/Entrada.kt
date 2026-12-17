// Leitura do console. Todas devolvem null quando a entrada acaba (Ctrl+D, Ctrl+Z ou fim de arquivo).
fun lerLinha(mensagem: String): String? {
    print(mensagem)
    return readlnOrNull()?.trim()
}

fun lerTextoObrigatorio(mensagem: String): String? {
    while (true) {
        val texto = lerLinha(mensagem) ?: return null
        if (texto.isNotEmpty()) return texto
        println("Esse campo não pode ficar em branco.")
    }
}

fun lerNumeroInteiro(mensagem: String, minimo: Int, maximo: Int = ESTOQUE_MAXIMO): Int? {
    while (true) {
        val texto = lerLinha(mensagem) ?: return null
        val numero = texto.toIntOrNull()
        if (numero != null && numero in minimo..maximo) return numero
        println("Digite um número inteiro de $minimo a $maximo.")
    }
}

fun lerPreco(mensagem: String): Double? {
    while (true) {
        val texto = lerLinha(mensagem) ?: return null
        val preco = converterPreco(texto)
        if (preco != null) return preco
        println("Preço inválido. Use um valor maior que zero, por exemplo 4,50.")
    }
}

private val COM_MILHAR = Regex("""\d{1,3}(\.\d{3})+(,\d{1,2})?""")
private val SIMPLES = Regex("""\d+([.,]\d{1,2})?""")

// Aceita "4,50", "4.50", "R$ 4,50", "4" e "1.234,90", com até 2 casas decimais.
// "1.000" é lido como mil, como se escreve no Brasil. Devolve null se não for um preço maior que zero.
fun converterPreco(texto: String): Double? {
    val limpo = texto.replace("R$", "").trim()
    val numero = when {
        COM_MILHAR.matches(limpo) -> limpo.replace(".", "").replace(",", ".")
        SIMPLES.matches(limpo) -> limpo.replace(",", ".")
        else -> return null
    }
    val valor = numero.toDouble()
    return if (valor > 0) valor else null
}
