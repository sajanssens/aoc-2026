package nl.bramjanssens

import kotlin.math.abs

fun main() {
    val s = "roygbv"
    var indexOfCurr = 0
    var dist = 0
    var curr = s[0]
    for (c in text(2, InputType.Main)) {
        indexOfCurr = s.indexOf(curr)
        var indexOfC = s.indexOf(c)
        if (indexOfC <= indexOfCurr) {
            indexOfC += s.length
        }
        dist += abs(indexOfC - indexOfCurr)
        curr = c
    }
    println(dist)

    // part 2
    val pairs = mutableListOf<Pair<Char, Int>>()
    for (c in text(2, InputType.Main)) {
        when (c) {
            'r' -> pairs.add(c to 6)
            'o' -> pairs.add(c to 1)
            'y' -> pairs.add(c to 2)
            'g' -> pairs.add(c to 3)
            'b' -> pairs.add(c to 4)
            'v' -> pairs.add(c to 5)
        }
    }
    pairs.sortByDescending { it.second }
    val rearranged = pairs.map { it.first }.joinToString("")
    // println(rearranged)

    indexOfCurr = 0
    dist = 0
    curr = s[0]
    for (c in rearranged) {
        indexOfCurr = s.indexOf(curr)
        var indexOfC = s.indexOf(c)
        if (indexOfC <= indexOfCurr) {
            indexOfC += s.length
        }
        dist += abs(indexOfC - indexOfCurr)
        curr = c
    }
    println(dist)
}
