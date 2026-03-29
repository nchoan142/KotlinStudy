package day4

private fun retrnsNameAndAge(): Pair<String, Int> {
    return Pair("John", 30)
    // or
    // return "John" to 30
}

fun main() {
    val nameAndAge: Pair<String, Int> = retrnsNameAndAge()
    println("Name: ${nameAndAge.first}, Age: ${nameAndAge.second}")

    // Destructuring declaration
    val (name: String, age: Int) = retrnsNameAndAge()
    println("Name: $name, Age: $age")

    val (name1, address1, age1) = Triple("John", 30, 50)
}