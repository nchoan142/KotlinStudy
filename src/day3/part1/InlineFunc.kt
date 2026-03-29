package day3.part1

fun executeTask(task: () -> Int) {
    val startMs = System.currentTimeMillis()
    val result = task()
    val endMs = System.currentTimeMillis()

    println("Execution time: ${endMs - startMs} ms")
    println("Result is $result")
}

inline fun executeTaskInline(task: () -> Int) {
    val startMs = System.currentTimeMillis()
    val result = task()
    val endMs = System.currentTimeMillis()

    println("Execution time: ${endMs - startMs} ms")
    println("Result is $result")
}

fun main() {
    executeTask {
        // Simulate some work
        println("Executing task...")
        Thread.sleep(1000)
        3 + 4
    }
}