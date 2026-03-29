package day2.part1

import javax.security.auth.callback.Callback

fun main() {
    println(caculate(a = 5, b = 10, ::sum))
}

fun sum(a: Int, b: Int) : Int {
    return a + b
}

fun caculate(
    a: Int,
    b: Int,
    operator: (Int, Int) -> Int) : Int
{
    val result = operator(a, b)
    return result
}