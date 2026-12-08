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
        if(indexOfC <= indexOfCurr) {
            indexOfC += s.length
        }
        dist += abs(indexOfC - indexOfCurr)
        curr = c
    }
    println(dist)
}
