
//prima litera a fiecarui cuvant o fac mare si sterg spatiile
fun String.toPascalCase(): String {
    val components = this.split(" ")
    var result: String = ""
    for (component in components) {
        result += component.capitalize()
    }
    return result
}


fun main() {
    val initialMap = mutableMapOf(
        1 to "iarna vara",
        2 to "toamna primavara",
        3 to "an castel"
    )

    val functor = MapFunctor(initialMap)

    val result = functor
        .map { "Test $it" }          // adaug "Test"
        .map { it.toPascalCase() }   //si apelez pascal

    //afisare
    for ((key, value) in result.getMap()) {
        println("$key -> $value")
    }

}
