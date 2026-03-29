package day3.part1

//private fun sumFunction(a: Int, b: Int): Int {
//    return a + b
//}
//
fun main() {
    val result: (Int, Int) -> Int = { a, b -> a - b }
}

//fun sum(a: Int, b: Int): Int {
//    return a + b
//}
//
//fun main() {
//    val result: (Int, Int) -> Int = ::sum
//    println(result.invoke(20, 30))
//
//    val isEven: (Int) -> Boolean = { it % 2 == 0 }
//}