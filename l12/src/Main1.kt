fun main() {
    val list = listOf(1, 21, 75, 39, 7, 2, 35, 3, 31, 7, 8)

    val result = list
        .filter { it >= 5 } //Eliminarea nr < 5
        .chunked(2) //Gruparea nr în perechi
        .map { it[0] * it[1] } //Multiplicarea nur
        .sum() //Sumarea

    println("Rezultatul final: $result")  //  2989
}
