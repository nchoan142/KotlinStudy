package day3.part2

data class Person(
    var name: String,
    var age: Int,
    var city: String,) {
    constructor() : this("", 0, "")
}

fun createPerson(): Person = Person().apply {
    name = "Jane Doe"
    age = 19
    city = "London"
}

fun main() {
    val person = createPerson()
    println(person)
// output: Person(name=Adam, age=32, city=London)
}