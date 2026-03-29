package day2.part1


//fun double(x: Int): Int = x * 2
//
class NguoiDung(val ten: String) {

    // 1. Biến này nằm trên cùng -> Chạy ĐẦU TIÊN
    val chaoHoi = "Xin chào $ten!".also { println(it) }

    // 2. Khối init thứ nhất -> Chạy THỨ HAI
    init {
        println("Khối init số 1 đang chạy...")
    }

    // 3. Biến này nằm giữa -> Chạy THỨ BA
    val doDaiTen = ten.length.also { println("Độ dài tên là: $it") }

    // 4. Khối init thứ hai -> Chạy THỨ TƯ
    constructor(ten: String, tuoi: Int) : this(ten) {
        println("Secondary Constructor đang chạy. Tuổi: $tuoi")
    }
    init {
        println("Khối init số 2 đang chạy...")
    }

    // 5. Secondary Constructor -> Chạy CUỐI CÙNG (Nếu được gọi)
}

fun main() {
    println("--- BẮT ĐẦU TẠO OBJECT ---")
    val user = NguoiDung("Android Dev", 20)
}

// this là đối tượng gọi hàm plus()
infix fun Int.plus(x: Int): Int = this + x


// Higher-order function
//fun caculateAndPrint(
//    a: Int,
//    b: Int,
//    operation: (Int, Int) -> Int
//) : Int {
//    val result = operation(a, b)
//    return result
//}

class TaiKhoan {
    var soDu = 0

    infix fun congThem(tien: Int) {
        this.soDu += tien
    }

    fun xuLy() {
        // Sử Infix Function
        this congThem 100
    }
}
