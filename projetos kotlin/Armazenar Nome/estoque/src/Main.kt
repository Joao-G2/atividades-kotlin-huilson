//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    var financeiro = 100.0
    val estoque = mutableListOf<Pair<String, Double>>()

    var opcao : String

    do {
        println("\n        Menu         ")
        println("1 compra")
        println("2 venda")
        println("3 estoque")
        println("4 financeiro")
        println("0 sair")

        opcao = readln().trim()

        when (opcao) {
            "1" -> {
                println("Nome do produto:")
                val nomeP = readln().trim()

                val precoP = readln().trim().toDoubleOrNull()

                if (precoP != null){
                    estoque.add(Pair(nomeP, precoP))
                    financeiro -= precoP
                    println("Produto comprado com sucesso!")
                }else {
                println("Preço onválido")
                }
            }

            "2" -> {
                println("Digite o nome do produto para vender: ")
                val nome = readln().trim()

                val produto = estoque.find { it.first == nome }

                if (produto != null) {
                    estoque.remove(produto)

                    val valorVenda = produto.second * 1.85
                    financeiro += valorVenda

                    println("Produto vendido por R$ %.2f".format(valorVenda))
                }else{
                    println("Produto não encontrado no estoque")
                }


            }

            "3" -> {
                println("         ESTOQUE         ")
                if(estoque.isEmpty()){
                 println("estoque vaziio")
                }else {
                    estoque.forEach {
                        println("produto: ${it.first} - R$ %.2f".format(it.second))
                    }
                }
            }

            "4" -> {
                println("         FINANCEIRO         ")
                println("Saldo atual: R$ %.2f".format(financeiro))
            }
        }

    } while (opcao != "0")
    println("Programa encerrado")



    }






