import java.text.Normalizer
import java.util.Locale

// Cada produto é um mapa mutável com nome, preço e quantidade em estoque.
typealias Produto = MutableMap<String, Any>

const val NOME = "nome"
const val PRECO = "preco"
const val QUANTIDADE = "quantidade"

// Limite de unidades por produto. Evita números absurdos e o estouro do Int na reposição.
const val ESTOQUE_MAXIMO = 100_000

fun criarProduto(nome: String, preco: Double, quantidade: Int): Produto =
    mutableMapOf(NOME to nome, PRECO to preco, QUANTIDADE to quantidade)

fun produtosIniciais(): MutableList<Produto> = mutableListOf(
    criarProduto("Café", 4.50, 10),
    criarProduto("Pão de Queijo", 3.00, 15),
    criarProduto("Bolo", 6.00, 8),
)

fun nomeDe(produto: Map<String, Any>): String = produto[NOME] as String

fun precoDe(produto: Map<String, Any>): Double = produto[PRECO] as Double

fun quantidadeDe(produto: Map<String, Any>): Int = produto[QUANTIDADE] as Int

private val BRASIL: Locale = Locale.forLanguageTag("pt-BR")

fun formatarPreco(valor: Double): String = String.format(BRASIL, "R$ %,.2f", valor)

// Tira a quantidade do estoque. Devolve false, sem mexer no estoque, se não houver o suficiente.
fun vender(produto: Produto, quantidade: Int): Boolean {
    val emEstoque = quantidadeDe(produto)
    if (quantidade > emEstoque) return false
    produto[QUANTIDADE] = emEstoque - quantidade
    return true
}

fun repor(produto: Produto, quantidade: Int) {
    produto[QUANTIDADE] = quantidadeDe(produto) + quantidade
}

// Busca sem diferenciar maiúsculas, acentos e espaços extras: "pao de queijo" acha "Pão de Queijo".
fun buscarProduto(produtos: List<Produto>, nome: String): Produto? =
    produtos.find { normalizar(nomeDe(it)) == normalizar(nome) }

private fun normalizar(texto: String): String =
    Normalizer.normalize(texto, Normalizer.Form.NFD)
        .replace(Regex("\\p{M}"), "")
        .trim()
        .replace(Regex("\\s+"), " ")
        .lowercase()
