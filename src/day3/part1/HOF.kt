package day3.part1

// adder là một Higher-Order Function (HOF)
private fun adder(firstNumber: Int): (Int) -> Int {
    val function: (Int) -> Int = { secondNumber ->
        println("Lambda is invoked with $firstNumber and $secondNumber")
        firstNumber + secondNumber
    }
    return function
}

fun main() {
    val ints = listOf(1, 2, 3, 4, 5)

    // filter, forEach là Higher-Order Functions (HOF)
    ints
        .filter { it % 2 == 0 } // Lọc các số chẵn
        .forEach{ println("Value is $it") }

    println("------------------------")

    val addOne = adder(20)
    println(addOne.invoke(100))
    println(addOne.invoke(1000))
}