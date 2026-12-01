package nl.bramjanssens

fun main() {
    val map = mutableMapOf<Int, Int>()
    for (i in lines(1, InputType.Main)) {
        val n = i.toInt()
        if (map[n] != null) map[n] = map[n]!! + 1 else map[n] = 1
    }
    println(map.entries.sortedByDescending { it.value }.take(3).map { e -> e.key }.reduce { acc, entry -> acc * entry })
    println(map.entries.sortedBy { it.value }.take(3).map { e -> e.key }.reduce { acc, entry -> acc * entry })
}
