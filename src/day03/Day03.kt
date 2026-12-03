package day03

import utils.Vec2
import utils.readInput
import kotlin.math.min

fun main() {
    val grid = readInput("day03/input")

    val part1 = part1(grid)
    val part2 = part2(grid)

    println(part1)
    println(part1 + part2)
}

fun part2(grid: List<String>) = (0..<grid.size).fold(0) { acc, y ->
    acc + (0..<grid[y].length).fold(0) { acc, x ->
        if (grid[y][x] == '#') {
            acc + findSquares(Vec2(x, y), grid)
        } else {
            acc
        }
    }
}


fun findSquares(pos: Vec2, grid: List<String>) = (pos.y ..<grid.size).fold(0) { acc, y2 ->
    acc + (pos.x..<grid.size).fold(0) { acc, x2 ->
        if (y2 != pos.y && x2 != pos.x && grid[y2][x2] == '#') {
            val pos2 = Vec2(x2, y2)

            if (completeSquare(pos, pos2, grid)) {
                acc + 1
            } else {
                acc
            }
        } else {
            acc
        }
    }
}

fun completeSquare(pos: Vec2, pos2: Vec2, grid: List<String>): Boolean {
    val vector = pos2 - pos

    try {
        if (grid[pos.y + vector.x][pos.x + -vector.y] == '#' && grid[pos2.y + vector.x][pos2.x + -vector.y] == '#') {
            return true
        }
    } catch (e: Exception) {}
    return false
}

fun part1(grid: List<String>) = (0..<grid.size).fold(0) { acc, y ->
    acc + (0..<grid[y].length).fold(0) { acc, x ->
        acc + if (grid[y][x] == '#') {
            val limit = min(grid.size - y, grid[x].length - x)
            (1..<limit).count { z -> (grid[y + z][x + z] == '#' && grid[y + z][x] == '#' && grid[y][x + z] == '#') }
        }
        else 0
    }
}