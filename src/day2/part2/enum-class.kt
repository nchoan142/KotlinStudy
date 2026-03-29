package day2.part2


enum class Gender {
    FEMALE,
    MALE,
    OTHER,
}

fun main() {
    val index: Int = 0

    when (Gender.entries[index]) {
        Gender.MALE -> println("Male")
        Gender.FEMALE -> println("Female")
        Gender.OTHER -> println("Other")
    }
}