package day4

fun main() {
    val person1 = Person("Alice", 30)
    val person2 = Person("Bob", 23)
    val person3 = Person("Charlie", 25)
    val person4 = Person("Diana", 28)

    // listPerson là read-only và immutable
    val listPerson = listOf(person1, person2, person3)

    // thêm phần tử vào danh sách không thay đổi được
    val newListPerson = listPerson + person4

    val listAfterRemove = newListPerson - person2

//    val updatePerson = listPerson.map {
//        if (it.name == "Alice") {
//            it.copy(name = "NCHoan")
//        } else {
//            it
//        }
//    }

//    updatePerson.forEach(::println)

    // Điều kiện trong {} là true thì sẽ thực hiện lọc
    // Có thể hiểu câu lệnh này là: "Lọc ra những người không phải là Alice"
    val removePerson = newListPerson.filter { it.name != "Alice" }

    removePerson.forEach(::println)
}


data class Person(val name: String, val age: Int)