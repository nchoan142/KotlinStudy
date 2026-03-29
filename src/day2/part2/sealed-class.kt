package day2.part2

sealed class Shape {
    abstract val area: Double

    data class Circle(val radius: Int) : Shape() {
        override val area: Double
            get() = Math.PI * radius * radius

    }

    data class Rectangle(val width: Double, val height: Double) : Shape() {
        override val area: Double
            get() = width * height
    }
}

fun doSomeThing(shape: Shape): Double {
    return when (shape) {
        is Shape.Circle -> shape.area
        is Shape.Rectangle -> shape.area
        // không có else thì compiler
        // sẽ báo lỗi
        else -> 0.0
    }
}

fun main() {
    val shape = Shape.Circle(10)
    println(doSomeThing(shape))
}