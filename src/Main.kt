import java.awt.print.Printable

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    println("***************** Atividade 01 *****************\n")

    var numeroParImpar = 342

    numeroParImpar %= 2
    when (numeroParImpar) {
        0 -> println("O resultado foi PAR $numeroParImpar")
        1 -> println("O resultado foi IMPAR $numeroParImpar")
    }

    println("\n*************************************************\n")

    println("\n***************** Atividade 02 *****************\n")

    var numeroStatus = 1

    if (numeroStatus < 0) {
        println("Número nevativo: $numeroStatus")
    }else if(numeroStatus > 0) {
        println("Número positivo: $numeroStatus")
    }else{
        println("ZERO")
    }

    println("\n*************************************************\n")

    println("\n***************** Atividade 03 *****************\n")

    var idade = 59

    if (idade < 12) {
        println("Criança")
    }else if (idade < 18) {
        println("Adolescente")
    }else if (idade < 60) {
        println("Adulto")
    }else{
        println("Idoso")
    }

    println("\n*************************************************\n")

    println("\n***************** Atividade 04 *****************")

    val tabuada = 1
    var inicial = 1
    var final = 10
    println("\nTabuada do número $tabuada \n")
    while (inicial <= final) {
        println("$tabuada * $inicial = ${tabuada * inicial}\n")

        inicial++

    }

    println("\n*************************************************\n")

    println("\n***************** Atividade 05  *****************")

    var arrayNumerico  = arrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9)
    var resultSoma = arrayNumerico.sum()
    println("\nO resultado da soma do ARRAY foi: $resultSoma")

    println("\n*************************************************\n")

    println("\n***************** Atividade 06  *****************")

    var numeroMaior  = arrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9)
    println("\nMaior número encontrado: ${numeroMaior.maxOrNull()}")

    println("\n*************************************************\n")

    println("\n***************** Atividade 07  *****************")

    var inicioNumerico = 10
    println("\nContagem Regressiva\n")
    while (inicioNumerico >= 1) {
        println(inicioNumerico)
        inicioNumerico--
    }

    println("\n*************************************************\n")

    println("\n***************** Atividade 08  *****************")
    var numerosPares = arrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
    var pegarNumero = numerosPares.filter { it % 2 == 0 }
    println("\nA soma somente dos números PAR é: ${pegarNumero.sum()}")

    println("\n*************************************************\n")


    println("\n***************** Atividade 09  *****************")
    var numeroDobro: Double = 2.5
    var result = dobrarNumero(numeroDobro)
    println("\nO dobro de $numeroDobro é $result")

    println("\n*************************************************\n")

    println("\n***************** Atividade 10  *****************")
    var media1 = 10.0
    var media2 = 20.0
    var media3 = 30.0
    var resultMedia = mediaAluno(media1, media2, media3)
    println("\nA média do aluno é: $resultMedia")

    println("\n*************************************************\n")

    println("\n***************** Atividade 11  *****************")
    var celsius: Double = 20.4
    var resultCelsius = celsiusFah(celsius)
    println("\nA conversão de celsius para Fahrenheit é: ${resultCelsius}F")

    println("\n*************************************************\n")
}



//09
fun dobrarNumero(a: Double):Double {
    return a * 2
}

//10
fun mediaAluno(a: Double, b: Double, c: Double):Double {
    return (a + b + c) /3
}

// 11
fun celsiusFah(c: Double): Double {
    var F = (c * 1.8) + 32
    return F
}
