package day3.part1
//    class Circle(val radius: Double) : Shape()
//    class Rectangle(val width: Double, val height: Double) : Shape()
//    class Square(val side: Double) : Shape()
//
//    fun getArea(shape: Shape): Double {
//        return when (shape) {
//            is Circle -> Math.PI * shape.radius * shape.radius
//            is Rectangle -> shape.width * shape.height
//            is Square -> shape.side * shape.side
//        }
//    }


sealed class Shape {
    data class Circle(val radius: Double) : Shape()
    data class Rectangle(val width: Double, val height: Double) : Shape()
    data class Square(val side: Double) : Shape()

    fun getArea(): Double = when (this) {
        is Circle -> Math.PI * radius * radius
        is Rectangle -> width * height
        is Square -> side * side
    }
}

fun main() {
    val circle = Shape.Circle(5.0)
    val rectangle = Shape.Rectangle(4.0, 6.0)
    val square = Shape.Square(3.0)

    println("Area of Circle: ${circle.getArea()}")
    println("Area of Rectangle: ${rectangle.getArea()}")
    println("Area of Square: ${square.getArea()}")
}