package day4

fun main() {
    val treeSet = sortedSetOf(
        People("Alice", 30),
        People("Bob", 25),
        People("Charlie", 35)
    )

    println(treeSet)
}


data class People(
    val name: String,
    val age: Int) : Comparable<People> {
    override fun compareTo(other: People): Int {
        if (this.name != other.name) {
            return this.age - other.age
        } else {
            return this.name.compareTo(other.name)
        }
    }
}