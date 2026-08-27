fun main() {
    var numeroParImpar = 341

    numeroParImpar %= 2
    when (numeroParImpar) {
        0 -> println("O resultado foi PAR")
        1 -> println("O resultado foi IMPAR")
    }

}