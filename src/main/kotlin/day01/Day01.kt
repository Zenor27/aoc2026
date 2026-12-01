package day01

import utils.readInput

private const val INPUT = "day01/input.txt"

fun part1(): Int {
    val lines = readInput(INPUT)
    val ids = lines.asSequence().map { line -> line.toInt() }
    val countById = mutableMapOf<Int, Long>();

    ids.forEach { id ->
        countById[id] = countById[id]?.plus(1) ?: 1
    }

    val maxId1 = countById.maxBy { it.value }.key
    countById.remove(maxId1);
    val maxId2 = countById.maxBy { it.value }.key
    countById.remove(maxId2)
    val maxId3 = countById.maxBy { it.value }.key
    countById.remove(maxId3)

    return maxId1 * maxId2 * maxId3
}

fun part2(): Int {
    val lines = readInput(INPUT)
    val ids = lines.asSequence().map { line -> line.toInt() }
    val countById = mutableMapOf<Int, Long>();

    ids.forEach { id ->
        countById[id] = countById[id]?.plus(1) ?: 1
    }

    val minId1 = countById.minBy { it.value }.key
    countById.remove(minId1);
    val minId2 = countById.minBy { it.value }.key
    countById.remove(minId2)
    val minId3 = countById.minBy { it.value }.key
    countById.remove(minId3)

    return minId1 * minId2 * minId3
}
