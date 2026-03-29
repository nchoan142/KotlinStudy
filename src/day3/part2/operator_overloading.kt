package day3.part2

data class Point(val x: Int, val y: Int) {
    // Viết dưới dạng member của class
    operator fun plus(other: Point): Point {
        return Point(this.x + other.x, this.y + other.y)
    }
}

// Viết dưới dạng Extension
operator fun Point.plusAssign(other: Point) {
    Point(this.x + other.x, this.y + other.y).run {
        println("x: $x, y: $y")
    }

}

// Viết dưới dạng Extension
operator fun Point.compareTo(other: Point): Int {
    return this.x - other.x
}


fun main() {
    val p1 = Point(1, 2)
    val p2 = Point(2, 3)
    println(p1 >= p2)
}