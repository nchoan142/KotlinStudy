package day4

fun main() {
    val hashMap: HashMap<String, Int> = hashMapOf(
        "key1" to 1, "key2" to 2, "key3" to 3
    )

    val newHashMap: Map<String, Int> = hashMap + mapOf(
        "key4" to 4, "key5" to 5
    )

    for ((key, value) in newHashMap) {
        println("$key: $value")
    }
}