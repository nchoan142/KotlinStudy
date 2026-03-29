package day3.part1
// abstract property
//    val area: Double
//
//    data class Circle(val radius: Double): ShapeInterface {
//        override val area: Double
//            get() = Math.PI * radius * radius
//    }

sealed interface ShapeInterface {
    data class Circle(val radius: Double): ShapeInterface
    data class Square(val side: Double): ShapeInterface
    data class Rectangle(val height: Double, val width: Double): ShapeInterface

    // Cách 1
//    fun caculateArea() = when (this) {
//        is Circle -> Math.PI * radius * radius
//        is Square -> side * side
//        is Rectangle -> height * width
//    }

    // Cách 2
//    fun caculateArea(): Double {
//        return when (this) {
//            is Circle -> Math.PI * this.radius * this.radius
//            is Square -> this.side * this.side
//            is Rectangle -> this.height * this.width
//        }
//    }

    // Cách 3
    fun caculateArea(shape: ShapeInterface): Double {
        return when (shape) {
            is Circle -> Math.PI * shape.radius * shape.radius
            is Square -> shape.side * shape.side
            is Rectangle -> shape.height * shape.width
        }
    }

//    fun getInfo() {
//        when (this) {
//            is Circle -> println("Circle with radius: $radius")
//            is Square -> println("Square with side: $side")
//            is Rectangle -> println("Rectangle with height: $height and width: $width")
//        }
//    }
}

fun main() {
    val circle = ShapeInterface.Circle(5.0)
    val square = ShapeInterface.Square(8.0)
    val rectangle = ShapeInterface.Rectangle(4.0, 6.0)
//
    println("Area of Circle: ${circle.caculateArea(circle)}")
    println("Area of Square: ${square.caculateArea(square)}")
    println("Area of Rectangle: ${rectangle.caculateArea(rectangle)}")
}