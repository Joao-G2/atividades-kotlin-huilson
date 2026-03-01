//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("Digite o primeiro número: ")
    var cuzcuz = readln().trim()
    var num1 = cuzcuz.toIntOrNull()


    println("Digite o segundo número: ")
    var apito = readln().trim()
    var num2 = apito.toIntOrNull()


    println("Escolha a operação entre +, -, * e /")
    var operacao : String =readln()

    var resultado = ""

    if (num1 != null && num2 != null) {

        if (operacao == "+") {
            resultado = ((num1 + num2).toString())

        } else if (operacao == "-") {
            resultado = ((num1 - num2).toString())
        } else if (operacao == "*") {
            resultado = ((num1 * num2).toString())
        } else if (operacao == "/") {
            resultado = ((num1 / num2).toString())
        }


        println("o resultado é: $resultado")
    }else {
        println("Erro, digite apenas números validos")
    }




}