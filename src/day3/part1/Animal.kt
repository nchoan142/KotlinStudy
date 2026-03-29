package day3.part1

//open class Animal {
    // Cho phép ghi đè
//    open fun makeSound() = println("Sound of animal: ")
//}

//class Dog : Animal() {
//    override fun makeSound() {
//        // Gọi phương thức của lớp cha
//        super.makeSound()
//        println("Dog is barking")
//    }
//}
//
//fun main() {
//    val animal: Animal = Dog()
//    animal.makeSound()
//}

//interface A {
//    fun showA()
//}
//
//interface B {
//    fun showB()
//}
//
//class Dog : Animal(), A, B {
//    override fun makeSound() {
//        super.makeSound()
//        println("Dog is barking")
//    }
//
//    override fun showA() {
//        TODO("Not yet implemented")
//    }
//
//    override fun showB() {
//        TODO("Not yet implemented")
//    }
//}

abstract class Animal {
    abstract fun makeSound()

    fun breathe() {
        println("Animal is breathing")
    }
}

class Dog : Animal() {
    // Bắt buộc phải ghi đè
    // phương thức makeSound
    override fun makeSound() {
        super.breathe()
        println("Dog is barking")
    }
}

fun main() {
    val animal: Animal = Dog()
    animal.makeSound()
}