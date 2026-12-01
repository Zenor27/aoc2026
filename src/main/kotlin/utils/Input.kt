package utils

fun readInput(path: String): List<String> {
    val resource = Thread.currentThread().contextClassLoader.getResource(path)
        ?: error("Input '$path' not found in src/main/resources")
    return resource.readText().trimEnd().lines()
}
