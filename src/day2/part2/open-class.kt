package day2.part2

open class DongVat {
    open fun keu() {
        println("Một tiếng kêu nào đó")
    }

    fun ngu() {
        println("Đang ngủ...")
    }
}

class Cho : DongVat() {
    override fun keu() {
        println("Gâu gâu")
    }
}

fun main() {
    val a = Cho()
    // ta có thể tạo instance
    // cho open class
    val b = DongVat()
    a.keu()
}