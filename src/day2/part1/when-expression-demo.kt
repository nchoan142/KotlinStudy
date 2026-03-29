package day2.part1

fun main() {
    val diemSo = 8
    val xepLoai = when (diemSo) {
        10 -> "Xuất sắc"
        9 -> "Giỏi"
        8, 7 -> "Khá"
        else -> "Trung bình"
    }
    println(xepLoai)
    // output: Khá
}