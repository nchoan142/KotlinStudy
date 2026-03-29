package day4

fun main() {
    lazy {}
    lazy (mode = LazyThreadSafetyMode.NONE) {}

    // lazy có 3 mode, giá trị trả về của lambda trong lazy
    // sẽ không đổi
    // LazyThreadSafetyMode.SYNCHRONIZED (đây là default mode)
    //      - Thread-safe
    //      - Chỉ 1 thread thực hiện lambda
    //      - Các thread khác sẽ lấy kết quả của thread này
    // LazyThreadSafetyMode.PUBLICATION:
    //      - Thread-safe
    //      - Các thread cùng thực hiện lambda
    //      - Thread nào thực hiện xong đầu tiên thì đó là kết quả
    //      - của lazy
    //      - Các thread khác sẽ dùng kết quả của thread này
    // LazyThreadSafetyMode.NONE:

    // LazyThreadSafetyMode.PUBLICATION:
    // default value is LazyThreadSafetyMode.SYNCHRONIZED



    // LazyThreadSafetyMode.PUBLICATION: use when use single thread
    //    - AtomicReference.compareAndSet (CAS)
    //    - thread-safe
    //    - initializer lambda can be called multiple times => value can be re-defined

    // LazyThreadSafetyMode.NONE:
    //    - no synchronization
    //    - not thread-safety
    //    - initializer lambda can be called multiple times => value can be re-defined


    val lazyValue: Lazy<Int> = lazy(mode = LazyThreadSafetyMode.PUBLICATION) {
        println("Calling lazy block...")
        Thread.sleep(1000)
        42
    }
}