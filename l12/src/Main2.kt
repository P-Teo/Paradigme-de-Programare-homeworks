import java.io.File

// Funcție pentru criptarea cu cifrul Caesar
fun caesarEncrypt(word: String, offset: Int): String {
    return word.map { char ->
        if (char.isLetter()) {
            val base: Char
            if (char.isUpperCase())
                base='A'
            else
                base='a'
            ((char-base+offset) % 26 +base.code).toChar()
        } else {
            char
        }
    }.joinToString("")
}

fun main() {
    val fileName = "in2.txt"
    val offset = 3

    val text = File(fileName).readText()

    val processedText = text.split("\\s+".toRegex())
        .map { word ->
            if (word.length>=4 && word.length<=7)
            {
                caesarEncrypt(word, offset)
            }
            else word
        }
        .joinToString(" ")

    println("Text modificat:")
    println(processedText)
}
