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

fun lerNumeroInteiro(mensagem: String, minimo: Int): Int? {
    while (true) {
        val texto = lerLinha(mensagem) ?: return null
        val numero = texto.toIntOrNull()
        if (numero != null && numero >= minimo) return numero
        println("Digite um número inteiro a partir de $minimo.")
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

// Aceita "4,50", "4.50", "R$ 4,50" e "4". Devolve null se não for um preço maior que zero.
fun converterPreco(texto: String): Double? {
    val limpo = texto.replace("R$", "").trim().replace(",", ".")
    val valor = limpo.toDoubleOrNull() ?: return null
    return if (valor > 0 && valor.isFinite()) valor else null
}
