# Cafeteria Kotlin

[![CI](https://github.com/SecVergueiro/cafeteria-kotlin/actions/workflows/ci.yml/badge.svg)](https://github.com/SecVergueiro/cafeteria-kotlin/actions/workflows/ci.yml)

Sistema de console em Kotlin para o gerente de uma cafeteria controlar produtos, vendas e estoque.

Projeto final da trilha **Linguagem Backend: Ágil e Escalável** (TIC em Trilhas / Venturus). O desafio pedia um programa que usasse condicionais (`if`/`when`), laços (`do-while`/`for`), funções, coleções (listas e mapas) e entrada e saída no console.

## O que dá pra fazer

```
1 - Listar produtos
2 - Adicionar novo produto
3 - Realizar venda
4 - Repor estoque de produto existente
0 - Sair
```

A cafeteria começa com três produtos:

| Produto       | Preço   | Estoque |
|---------------|---------|---------|
| Café          | R$ 4,50 | 10      |
| Pão de Queijo | R$ 3,00 | 15      |
| Bolo          | R$ 6,00 | 8       |

## Exemplo de uso

Vendendo 3 cafés e cadastrando um croissant pela opção de reposição (o menu, que aparece de novo depois de cada opção, foi tirado daqui pra ficar curto):

```
Escolha uma opção: 3
Produto vendido: cafe
Quantidade vendida: 3
Venda registrada: 3 x Café = R$ 13,50. Restam 7 em estoque.

Escolha uma opção: 4
Produto a repor: Croissant
Produto "Croissant" não encontrado. Deseja adicioná-lo como novo produto? (s/n): s
Preço (ex.: 4,50): 8,00
Quantidade em estoque: 6
Croissant adicionado: R$ 8,00, 6 unidade(s) em estoque.

Escolha uma opção: 1

Produto          Preço  Estoque
Café           R$ 4,50        7
Pão de Queijo  R$ 3,00       15
Bolo           R$ 6,00        8
Croissant      R$ 8,00        6
```

## Como rodar

Precisa do JDK 17 ou mais novo. O Gradle vem junto no projeto (`gradlew`).

```bash
./gradlew run -q --console=plain     # Linux, macOS ou Git Bash
gradlew.bat run -q --console=plain   # Windows (cmd ou PowerShell)
```

Também dá pra abrir a pasta no IntelliJ IDEA e rodar o `main` em `src/main/kotlin/Main.kt`.

Se o terminal do Windows mostrar os acentos trocados, rode `chcp 65001` antes. Os nomes dos produtos também podem ser digitados sem acento: `pao de queijo` encontra `Pão de Queijo`.

## Testes

```bash
./gradlew test
```

Os testes cobrem as regras de estoque, a leitura de preço e de números, cada opção do menu e uma jornada completa do gerente, simulando o que seria digitado no console. O GitHub Actions roda tudo em cada pull request.

## Algumas escolhas

O enunciado pede que cada produto seja um mapa (nome, preço e quantidade) guardado numa lista, então mantive assim. Pra não espalhar `as String` e `as Int` pelo código, criei `nomeDe`, `precoDe` e `quantidadeDe`.

Quando o que foi digitado não serve (texto no lugar de número, preço zero, nome em branco), o programa pede de novo. O preço aceita `4,50`, `4.50`, `R$ 4,50` e `1.234,90`, com no máximo duas casas. Cada produto pode ter até 100.000 unidades, o que também evita estourar o `Int` numa reposição grande.

A busca por nome ignora maiúsculas e acentos, porque no console é fácil digitar diferente do cadastro.

Numa venda maior que o estoque nada é descontado, e o programa mostra quanto tem.

## Estrutura

```
src/main/kotlin/
  Main.kt        menu com do-while e when
  Operacoes.kt   listarProdutos, adicionarProduto, realizarVenda, reporEstoque
  Produtos.kt    dados iniciais e regras (vender, repor, buscar, formatar preço)
  Entrada.kt     leitura e validação do que é digitado
src/test/kotlin/ testes com kotlin.test (JUnit 5)
```
