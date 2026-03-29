package day3.part2

private fun randomEvenIntOrNull(): Int? {
    val randomInt: Int = (1..4).random()
    return if (randomInt % 2 == 0) randomInt else null

//    return if (randomInt % 2 == 0) {
//        randomInt
//    } else {
//        null
//    }

//    if (randomInt % 2 == 0) {
//        return randomInt
//    } else {
//        return null
//    }
}

private fun handleEvenInt(i: Int): String {
    println("Value is $i")
    return "OK"
}


//private fun sumUsingElvis(a: Int?, b: Int?, c: Int?): Int? {
//    a ?: return null
//    b ?: return null
//    c ?: return null
//    return a + b + c
//}
//
private fun sumUsingLet(a: Int?, b: Int?, c: Int?): Int? {
    return a?.let {
        b?.let {
            c?.let {
                a + b + c
            }
        }
    }
}

fun main() {
//    val i = ramdomEvenIntOrNull()
//    if (i != null) {
//        println("Random even integer: $i")
//    }

//    ramdomEvenIntOrNull()?.let { println("Value is $it") }

    // let(::handleEvenInt) <=> let { i -> handleEvenInt(i) }
    val result: String? = randomEvenIntOrNull()?.let(::handleEvenInt)
    println(result)
}