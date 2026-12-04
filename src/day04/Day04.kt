package day04

import utils.readInput

fun main() {
    val input = readInput("day04/test")

    val part1 = input.fold(0) { acc, barcode -> acc + findPattern(barcode) }

    println(part1)
}

fun findPattern(barcode: String): Int {
    val result = explore(barcode.take(1), barcode)
    println(result)
    return result.length
}

const val COLORS = "roygbv"

fun explore(fragment: String, barcode: String): String {
    if (fragment.last() == '?') {
        val nextFragments = COLORS.map { c -> fragment.dropLast(1) + c }

        val results = nextFragments.map { explore(it, barcode) }.filter { it.isNotEmpty() }

        return results.minBy { it.length }

    } else if (testPattern(fragment, barcode)) {
        return fragment
    } else {
        return if (fragment.length == barcode.length) {
            ""
        } else {
            explore(fragment + barcode[fragment.length], barcode)
        }
    }
}


fun testPattern(pattern: String, barcode: String) = barcode.indices.all {
    barcode[it] == '?' || barcode[it] == pattern[it % pattern.length]
}
