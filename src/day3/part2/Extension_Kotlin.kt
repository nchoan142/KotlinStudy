package day3.part2

import java.math.BigInteger

val String.isPhoneNumber: Boolean
    get() = this.matches("^\\d{10}$".toRegex())

val String.countWordSpace: Int
    get() = this.split(" ").size

fun Int.isEvenTrue(): Boolean {
    return this % 2 == 0
}

//fun Integer.toBigInteger(): BigInteger = BigInteger.valueOf(this.toLong())

//fun Integer.toBigInteger(): BigInteger {
//    return BigInteger.valueOf(this.toLong())
//}

class ResponseData(val data: String, val code: Int)

val ResponseData.isSuccess: Boolean
    get() = this.code == 200

fun main() {
//    val intValue = Integer.valueOf(10)
//    val bigIntValue = intValue.toBigInteger()
//    println("BigInteger value: $bigIntValue")

//    val numberPhone: String = "0123456789"
//    val isPhoneNumber: Boolean = numberPhone.isPhoneNumber
//    println(isPhoneNumber)

    val str = "Hel l o"
    val count = str.countWordSpace
    println("Count of words separated by space: $count")
//
//    val number: Int = 25
//    println(number.isEvenTrue())
}


