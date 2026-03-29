package day3.part2

fun main() {
    println("Before throwing exception")
//    throw Exception("Exception occurred", RuntimeException("Runtime exception as cause"))
    throw NameIsNullException()
    println("After throwing exception")
}

class NameIsNullException() : Exception("Name is null")