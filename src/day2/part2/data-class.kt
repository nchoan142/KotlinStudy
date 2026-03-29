package day2.part2

data class User(
    val name: String,
    val age: Int
)

fun main() {
    val u1 = User(name = "NCHoan", age = 18)
    // componentN() - Destructuring
    val (name: String, age: Int) = u1
    println("$name, $age")
}