package day3.part1

private class Person {
    infix fun runWith(speed: Int) {
        println("Person is running with speed $speed")
    }
}

fun main() {
    val person = Person()
    person runWith 10
    person runWith 20
    person runWith 30
}