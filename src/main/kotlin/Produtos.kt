import java.util.Locale

// Cada produto é um mapa mutável com nome, preço e quantidade em estoque.
typealias Produto = MutableMap<String, Any>

const val NOME = "nome"
const val PRECO = "preco"
const val QUANTIDADE = "quantidade"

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

fun formatarPreco(valor: Double): String = String.format(BRASIL, "R$ %.2f", valor)
