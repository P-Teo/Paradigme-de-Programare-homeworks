import java.io.File
fun adaugareCuv(dictionar: HashMap<String, String>) {
    while (true) {
        println("cuv în engleză sau 'stop' pentru sfarsit:  ")
        val engl = readln().trim()
        if (engl.lowercase() == "stop") break
        println("traducerea in ro este: ")
        val ro= readln().trim()
        dictionar[engl] = ro
        println("cuv nou este: $engl-> $ro\n")
    }
}

fun salveaza(numeFisier: String, continut: String) {
    try {
        File(numeFisier).writeText(continut)
        println("\nPovestea este salvata in fisierul '$numeFisier'.")
    } catch (e: Exception) {
        println("eroare la salvarea pov in fisier: ${e.message}")
    }
}
fun citesteDictionar(numeFisier: String): HashMap<String, String>
{
    val dictionar = hashMapOf<String, String>()
    val fisier = File(numeFisier)
    if (fisier.exists())
    {
        fisier.forEachLine { linie ->
            val (eng, ro) = linie.split("=").map { it.trim() }
            dictionar[eng] = ro
        }
        println("dictionarul este citit")
    } else
    {
        println("Fișierul nu există.")
    }
    return dictionar
}



fun main(args : Array<String>){
    val Dictionar = hashMapOf<String, String>(
        "Once"                to  "Odata",
        "upon"                to  "ca",
        "a"                   to  "",
        "time"                to  "niciodata",
        "there"               to  "acolo",
        "was"                 to  "a fost",
        "an"                  to  "o",
        "old"                 to  "batrana",
        "woman"               to  "femeie",
        "who"                 to  "care",
        "loved"               to  "iubea",
        "baking"              to  "sa gateasca",
        "gingerbread"         to  "turta dulce",
        "She"                 to  "Ea",
        "would"               to  "ar fi",
        "bake"                to  "gatit",
        "gingerbread"         to  "turta dulce",
        "cookies"             to  "biscuiti",
        "cakes"               to  "prajituri",
        "houses"              to  "case",
        "and"                 to  "si",
        "people"              to  "oameni",
        "all"                 to  "toti",
        "decorated"           to  "decorati",
        "with"                to  "cu",
        "chocolate"           to  "ciocolata",
        "peppermint"          to  "menta",
        "caramel"             to  "caramel",
        "candies"             to  "bomboane",
        "colored"             to  "colorate",
        "ingredients"         to  "ingrediente"
    )

    val Poveste = "Once upon a time there was an old woman who loved baking gingerbread. She would bake gingerbread cookies, cakes, houses and gingerbread people, all decorated with chocolate and peppermint, caramel candies and colored ingredients."

    val words1 = Poveste.split(" ")

    println("Cuvintele din poveste [${words1.count()}]:")
    for (word in words1)
        print(word + " ")

    val words2 = mutableListOf<String>()
    for (word in words1){
        words2.add(word.trim(',','.'))
    }
    println("\n")
    println("Povestea tradusa ar suna cam asa:")
    for (item in words2){
        if (Dictionar.contains(item))
            print(Dictionar[item])
        else
            print("[$item]")
        print(" ")
    }
    //2

    val povt = words2.joinToString(" ") { Dictionar[it] ?: "[$it]" }
    salveaza("pov.txt", povt)

    print(" \n")

    //1
    adaugareCuv(Dictionar)

    //3 ccccccitire dictionar din fisier
    val nume = "dictionar.txt"
    val Dictionar2 = citesteDictionar(nume)

}