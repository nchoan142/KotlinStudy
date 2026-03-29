package day2.part2

abstract class Human constructor(name: String, val age: Int,) {

    // abstract class có thể có
    // thuộc tính, phương thức abstract hoặc non-abstract
    lateinit var address: String
    abstract val major: String
    abstract fun printInfo()
    abstract fun work()
}

class Developer constructor(
    val nameDeveloper: String,
    val ageDeveloper: Int,
    override val major: String,) : Human(nameDeveloper, ageDeveloper) {

    override fun printInfo() {
        println("Developer $nameDeveloper, $age, $major")
    }

    override fun work() {
        println("$nameDeveloper is coding an Android app")
    }
}

fun main() {
    val human = Developer(
        "Nguyen Cong Hoan",
        26,
        "Android Developer",)
    human.printInfo()
    human.work()
}