package day02

import utils.readInput

private const val INPUT = "day02/input.txt"

// Yeah could have been dynamically created, but it's late...
private val WAYPOINTS_DISTANCES = mapOf(
    'r' to mapOf('o' to 1, 'y' to 2, 'g' to 3, 'b' to 4, 'v' to 5, 'r' to 6),
    'o' to mapOf('y' to 1, 'g' to 2, 'b' to 3, 'v' to 4, 'r' to 5, 'o' to 6),
    'y' to mapOf('g' to 1, 'b' to 2, 'v' to 3, 'r' to 4, 'o' to 5, 'y' to 6),
    'g' to mapOf('b' to 1, 'v' to 2, 'r' to 3, 'o' to 4, 'y' to 5, 'g' to 6),
    'b' to mapOf('v' to 1, 'r' to 2, 'o' to 3, 'y' to 4, 'g' to 5, 'b' to 6),
    'v' to mapOf('r' to 1, 'o' to 2, 'y' to 3, 'g' to 4, 'b' to 5, 'v' to 6),
)

fun part1(): Int {
    val lines = readInput(INPUT)
    val program = lines.reduce { a, b -> a + b }
    var currentWaypoint = 'r'
    var totalDistance = 0
    for (waypoint in program) {
        totalDistance += WAYPOINTS_DISTANCES[currentWaypoint]!![waypoint]!!
        currentWaypoint = waypoint
    }

    return totalDistance
}

fun part2(): Int {
    val lines = readInput(INPUT)
    var program = lines.reduce { a, b -> a + b }
    var currentWaypoint = 'r'
    var totalDistance = 0
    while (program.isNotBlank()) {
        val (bestIndex, bestWaypoint) = findBestWaypoint(currentWaypoint, program)
        program = program.removeRange(bestIndex, bestIndex + 1)
        totalDistance += WAYPOINTS_DISTANCES[currentWaypoint]!![bestWaypoint]!!
        currentWaypoint = bestWaypoint
    }

    return totalDistance
}


fun findBestWaypoint(currentWaypoint: Char, program: String): Pair<Int, Char> {
    val currentWaypointDistances = WAYPOINTS_DISTANCES[currentWaypoint]!!
    val (bestIndex, bestWaypoint) = program.withIndex().maxBy { (_, waypoint) -> currentWaypointDistances[waypoint]!! }
    return bestIndex to bestWaypoint
}