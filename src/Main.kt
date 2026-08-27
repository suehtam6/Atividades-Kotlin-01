fun main() {

    println("***************** Atividade 01 *****************\n")

    var numeroParImpar = 341
    exercicio1(numeroParImpar)

    println("\n*************************************************\n")



    println("\n***************** Atividade 02 *****************\n")

    var numeroStatus = -1
    exercicio2(numeroStatus)

    println("\n*************************************************\n")



    println("\n***************** Atividade 03 *****************\n")

    var idade = 59
    exercicio3(idade)


    println("\n*************************************************\n")



    println("\n***************** Atividade 04 *****************")

    val tabuada = 1
    var inicial = 1
    var final = 10
    exercicio4(tabuada, inicial, final)

    println("\n*************************************************\n")



    println("\n***************** Atividade 05  *****************")

    var arrayNumerico  = arrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9)
    exercicio5(arrayNumerico)

    println("\n*************************************************\n")



    println("\n***************** Atividade 06  *****************")

    var numeroMaior  = arrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9)
    exercicio6(numeroMaior)

    println("\n*************************************************\n")



    println("\n***************** Atividade 07  *****************")

    var inicioNumerico = 10
    exercicio7(inicioNumerico)

    println("\n*************************************************\n")



    println("\n***************** Atividade 08  *****************")
    var numerosPares = arrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
    exercicio8(numerosPares)

    println("\n*************************************************\n")



    println("\n***************** Atividade 09  *****************")
    var numeroDobro: Double = 2.5
    var result = dobrarNumero(numeroDobro)
    println("\nO dobro de $numeroDobro é $result")

    println("\n*************************************************\n")



    println("\n***************** Atividade 10  *****************")
    var media1 = 8.0
    var media2 = 9.0
    var media3 = 7.0
    var resultMedia = mediaAluno(media1, media2, media3)
    println("\nA média do aluno é: $resultMedia")

    println("\n*************************************************\n")



    println("\n***************** Atividade 11  *****************")
    var celsius: Double = 20.4
    var resultCelsius = celsiusFah(celsius)
    println("\nA conversão de celsius para Fahrenheit é: ${resultCelsius}F")

    println("\n*************************************************\n")
}

//01
fun exercicio1(a:Int) {
    var numeroParImpar = a

    numeroParImpar %= 2
    when (numeroParImpar) {
        0 -> println("O resultado foi PAR $numeroParImpar")
        1 -> println("O resultado foi IMPAR $numeroParImpar")
    }

}

//02
fun exercicio2(a:Int) {

    val numeroStatus = a

    if (numeroStatus < 0) {
        println("Número nevativo: $numeroStatus")
    }else if(numeroStatus > 0) {
        println("Número positivo: $numeroStatus")
    }else{
        println("ZERO")
    }
}

//03
fun exercicio3(a:Int) {

    val idade = a

    if (idade < 12) {
        println("Criança")
    }else if (idade < 18) {
        println("Adolescente")
    }else if (idade < 60) {
        println("Adulto")
    }else{
        println("Idoso")
    }
}

//04
fun exercicio4(a:Int, b:Int, c:Int) {

    val tabuada = a
    var inicial = b
    val final = c


    println("\nTabuada do número $tabuada \n")
    while (inicial <= final) {
        println("$tabuada * $inicial = ${tabuada * inicial}\n")

        inicial++

    }
}

//05
fun exercicio5(a:Array<Int>) {

    var resultSoma = a.sum()
    println("\nO resultado da soma do ARRAY foi: $resultSoma")
}

//06
fun exercicio6(a:Array<Int>) {

    println("\nMaior número encontrado: ${a.maxOrNull()}")
}

//07
fun exercicio7(a:Int){

    var inicioNumerico = a

    println("\nContagem Regressiva\n")
    while (inicioNumerico >= 0) {
        println(inicioNumerico)
        inicioNumerico--
    }

}

//08
fun exercicio8(a:Array<Int>) {

    var pegarNumero = a.filter { it % 2 == 0 }
    println("\nA soma somente dos números PAR é: ${pegarNumero.sum()}")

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


