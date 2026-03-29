package day2.part2

class PhanSo(val inputTuSo: Int, val inputMauSo: Int) {
    var tuSo = inputTuSo
    var mauSo = inputMauSo
    fun congPhanSo(tuSo: Int, mauSo: Int) : String {
        val ketQuaTuSo = (this.tuSo) * mauSo + (tuSo * this.mauSo)
        val ketQuaMauSo = this.mauSo * mauSo
        return "$ketQuaTuSo/$ketQuaMauSo"
    }

    fun inPhanSo() {
        println("Phan So: $tuSo/$mauSo")
    }
}

fun main() {
    val ps1 = PhanSo(3, 4)
    ps1.inPhanSo()
    println(ps1.congPhanSo(5, 3))
}
