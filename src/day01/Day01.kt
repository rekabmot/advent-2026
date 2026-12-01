package day01

import utils.readInput

fun main() {
    val input = readInput("day01/input")
        .groupBy { it }
        .values
        .sortedByDescending { it.size }
        .map { it[0].toInt() }

    val part1 = input.take(3).fold(1, Int::times)
    val part2 = input.takeLast(3).fold(1, Int::times)

    println(part1)
    println(part2)
}