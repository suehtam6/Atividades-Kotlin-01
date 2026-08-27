fun main(){
    var celsius = 20.4
    println("\nA conversão de celsius para Fahrenheit é: ${celsiusFah(celsius)}°F")
}

fun celsiusFah(c: Double): Double {
    var F = (c * 1.8) + 32
    return F
}