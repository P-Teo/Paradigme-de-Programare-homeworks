import java.io.File
import kotlin.math.sqrt

fun distance(p1: Pair<Int, Int>, p2: Pair<Int, Int>): Double {
    val dx = (p2.first - p1.first).toDouble()
    val dy = (p2.second - p1.second).toDouble()
    return sqrt(dx * dx + dy * dy)
}

fun main() {
    val filename = "in3.txt"
    val lines = File(filename).readLines()

    val n = lines[0].toInt()

    //citesc linii si formez perechi
    val points = lines.drop(1).map { line ->
        val (x, y) = line.trim().split("\\s+".toRegex()).map { it.toInt() }
        Pair(x, y)
    }

    //distanta puncte consecutive
    val distances = points.zipWithNext { p1, p2 -> distance(p1, p2) }

    // distanta primu ultimu punct
    val lastToFirst = distance(points.last(), points.first())

    val perimeter = distances.sum() + lastToFirst

    println("Perimetrul poligonului este: $perimeter")
}
