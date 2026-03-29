package day3.part1

import kotlin.random.Random

class DemoCompanionObject {

    companion object {

        const val number = 0
        const val string: String = "Hello, Companion Object!"
    }
}

fun main() {
    // Truy cập vào các thuộc tính và phương thức của companion object
    println("Number: ${DemoCompanionObject.number}")
    println("String: ${DemoCompanionObject.string}")
}