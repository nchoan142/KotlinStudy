package day4

fun main() {
    // thêm phần tử vào read-only list
    val listReadOnly: List<Int> = listOf(1, 2, 3, 4, 5)
    val newListReadOnly: List<Int> = listReadOnly + 190

    for (item in newListReadOnly) {
        println(item)
    }
    
    val emptyListReadOnly: List<Int> = emptyList()
    val buildListReadOnly: List<Int> = buildList {
        add(1)
        add(2)
        add(3)
        add(4)
        add(5)
    }

    for (item in buildListReadOnly) {
        println(item)
    }

    // Mutable list
    val mutableList = mutableListOf(1, 2, 3, 4, 5)
    mutableList.add(10)

    // ArryaList
    val arrayList: ArrayList<Int> = arrayListOf(1, 2, 3, 4, 5)
}