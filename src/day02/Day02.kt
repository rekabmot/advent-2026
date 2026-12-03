package day02

import utils.readText

const val WAYPOINTS = "roygbvroygbv"

fun main() {
    val instructions = readText("day02/input")

    println(part1(instructions))
    println(part2(instructions))
}

fun part1(instructions: String) = ("r$instructions").windowed(2).fold(0) { acc, window ->
    acc + getDistance(Pair(window.first(), window.last()))
}

fun getDistance(window: Pair<Char, Char>): Int {
    val firstIndex = WAYPOINTS.indexOfFirst { it == window.first }
    return WAYPOINTS.drop(firstIndex + 1).indexOfFirst { it == window.second } + 1
}

fun part2(instructions: String): Int {
    var currentPos = 'r'
    var totalDistance = 0
    val queue = instructions.toMutableList()

    while (queue.isNotEmpty()) {
        while (queue.contains(currentPos)) {
            totalDistance += 6
            queue.removeAt(queue.indexOfFirst { it == currentPos })
        }

        if (queue.isNotEmpty()) {
            val next = nextLetter(currentPos, queue)

            totalDistance += next.first
            currentPos = next.second

            queue.removeAt(queue.indexOfFirst { it == currentPos })
        }
    }

    return totalDistance
}

fun nextLetter(currentLetter: Char, remainingLetters: List<Char>) = remainingLetters
    .toSet()
    .maxBy { getDistance(Pair(currentLetter, it)) }
    .let { Pair(getDistance(Pair(currentLetter, it)), it) }
