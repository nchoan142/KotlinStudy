package day2.part2

class NormalStudent(val id: String, val name: String, val age: Int)

// mutable: có thể thay đổi giá trị
// tránh sử mutable trong data class
// tránh sử dụng var trong data class
data class Student (val id: String, val name: String, val age: Int)

fun main() {
    demoNormalStudent()
    println("-------------")
    demoStudent()

//    val student = Student("2", "NQA", 23)
    // Destructuring
    // Lấy giá trị từ 1 đối tượng và gán vào các biến
//    val (id, name, age) = student
//    println("id: $id, name: $name, age: $age")
//    println("id: ${student.id}, name: ${student.name}, age: ${student.age}")
}

fun demoNormalStudent(): Unit {
    val normalStudent1 = NormalStudent("1", "NCHoan", 25)
    val normalStudent2 = NormalStudent("1", "NCHoan", 25)
    println(normalStudent1 == normalStudent2)
    println(normalStudent1 === normalStudent2)
//    println(normalStudent1.toString())
//    println(normalStudent2.toString())
//    println(normalStudent1.hashCode())
//    println(normalStudent2.hashCode())
}

fun demoStudent(): Unit {
    var student1 = Student("1", "NCHoan", 25)
    var student2 = Student("1", "NCHoan", 26)
    println(student1 == student2)
    println(student1 === student2)
//    println(student1.toString())
//    println(student2.toString())
//    println(student1.hashCode())
//    println(student2.hashCode())

//    val student = student1.copy()
//    println("copy student: $student")
}