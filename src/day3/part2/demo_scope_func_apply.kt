package day3.part2

// apply trả về chính đối tượng(object) gọi nó
//private fun createDemoUser(): DemoUser {
//    val demoUser = DemoUser().apply {
//        name = "nchoan142"
//        email = "nchoan142@gmail.com"
//        age = 25
//    }
//    return demoUser
//}

private fun createDemoUser(): DemoUser =
    DemoUser().apply {
        name = "nchoan142"
        email = "nchoan142@gmail.com"
        age = 25
    }


fun main() {
    // Sử dụng apply để khởi tạo đối tượng DemoUser
    val user = createDemoUser()

    println(user)
}