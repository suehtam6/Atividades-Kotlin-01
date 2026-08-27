fun main(){
    var media1 = 10.0
    var media2 = 10.0
    var media3 = 10.0

    println("\nA média do aluno é: ${mediaAluno(media1, media2, media3)}")
}

//10
fun mediaAluno(media1: Double, media2: Double, media3: Double):Double {
    return (media1 + media2 + media3) /3
}