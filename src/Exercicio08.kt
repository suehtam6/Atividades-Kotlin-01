fun main(){
    var arrayNumerico  = arrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9)
    var pegarNumero = arrayNumerico.filter { it % 2 == 0 }
    println("\nA soma somente dos números PAR é: ${pegarNumero.sum()}")
}