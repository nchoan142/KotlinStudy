package day3.part2

fun sum(a: Int, b: Int): Int = a + b

fun main() {
    val result: (Int, Int) -> Unit = { a, b ->
        println(a + b)
    }
    println(result(1, 2))
}



