package day3.part2

private fun createNames(): List<String> {
    return listOf("NCHoan", "nchoan142", "nchoan.tt32", "Alice", "Bob")
}

//private fun createNamesWithLogging(): List<String> {
//    val name = createNames()
//    println("[DEBUG] Names: $name")
//    return name
//}

private fun createNamesWithLogging(): List<String> =
    createNames().also {
        println("[DEBUG] Names: $it")
}

fun main() {
    val name = createNamesWithLogging()
    println("Size of names: ${name.size}")
}