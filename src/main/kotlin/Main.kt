import kotlin.system.exitProcess

val days = mapOf(
    1 to mapOf(1 to { day01.part1() }, 2 to { day01.part2() }),
    2 to mapOf(1 to { day02.part1() }, 2 to { day02.part2() }),
)

fun main(args: Array<String>) {
    val day = args.getOrNull(0)?.let { it.toIntOrNull() ?: fail("Invalid day '$it'") }
    val part = args.getOrNull(1)?.let { it.toIntOrNull() ?: fail("Invalid part '$it'") }

    val selectedDays = if (day == null) days else {
        mapOf(day to (days[day] ?: fail("Unknown day $day (available: ${days.keys.joinToString()})")))
    }

    for ((d, parts) in selectedDays) {
        val selectedParts = if (part == null) parts else {
            mapOf(
                part to (parts[part] ?: fail("Unknown part $part for day $d (available: ${parts.keys.joinToString()})"))
            )
        }
        for ((p, solve) in selectedParts) {
            println("Day $d part $p: ${solve()}")
        }
    }
}

private fun fail(message: String): Nothing {
    System.err.println(message)
    System.err.println("Usage: [day] [part]")
    exitProcess(1)
}
