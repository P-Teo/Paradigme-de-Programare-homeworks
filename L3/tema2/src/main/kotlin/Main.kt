import java.io.File
import java.util.regex.Pattern

fun modificare(inputText: String): String {

    var nou = inputText.replace(Regex("\\s*\\d+\\s*"), "\n")//(presupunem că sunt pe linii separate, formate din spații și cifre) eliminam nr paginii
    nou = nou.replace(Regex("([ \t]+)"), " ")// cautam spatii albe//in loc de spatii multiple punem un spatiu
    nou= nou.replace(Regex("(\n)+"), "\n")// cautam secvente de linii urmate sau precedate de spatii libere si le inlocuim cu o linie
    return nou
}

fun processEbook(inputFilePath: String, outputFilePath: String) {
    try {
        // Citim textul din fișier
        val ebookContent = File(inputFilePath).readText()
        // modificam textul
        val text_nou= modificare(ebookContent)
        // scriem textul in fisier
        File(outputFilePath).writeText(text_nou)
        println("Textul modificat se afla in: $outputFilePath")
    } catch (e: Exception)
    {
        println("Eroare: ${e.message}")
    }
}

fun main() {
    // citim fisierul din care o sa preluam textul
    print("Introduceți calea fișierului de intrare (ebook.txt): ")
    val inputFilePath = readLine()!!
    //citim fiserul in care punem textul modificat
    print("Introduceți calea fișierului de ieșire (nou.txt): ")
    val outputFilePath = readLine()!!
    // Procesăm fișierul eBook
    processEbook(inputFilePath, outputFilePath)
}



