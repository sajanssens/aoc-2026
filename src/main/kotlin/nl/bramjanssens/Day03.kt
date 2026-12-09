package nl.bramjanssens

import kotlin.math.min

fun main() {

    val text = lines(2, InputType.Main)
    val width = text[0].length
    val height = text.size
    var squares = 0

    for (y in text.indices) {
        for (x in text[y].indices) {
            val c = text[y][x]
            // println(c)
            // if (c == '#') {
                // println("found tree at $x, $y")
                for (i in 1..<min(width - x, height - y)) {
                    if (text[y][x] == '#' && text[y][x + i] == '#' && text[y + i][x] == '#' && text[y + i][x + i] == '#') {
                        println("found square at $x, $y, $i")
                        squares++
                        // break
                    }
                    for (j in 1..<i) {
                        if (text[y][x + j] == '#' && text[y + j][x + i] == '#' && text[y + i - j][x] == '#' && text[y + i][x + i - j] == '#') {
                            println("found rotated square at $x, $y, $i")
                            squares++
                            // break
                        }
                    }
                // }
            }
        }
    }
    println(squares)

    // for (c in forest) {
    //     println(c.joinToString(""))
    // }
}
