package day3.part2

class DemoUser {
    var name = "NCHoan"
    var email = "nchoan142@gmail.com"
    var age = 25

    fun excuteAction(): String {
        println("$this is executing an action")
        return "OK"
    }

    fun printInfor(): Unit {
        print("$name $email $age")
    }
}

private fun handleStatusCode(statusCode: String) {
    println("Status code is $statusCode")
}


fun main() {
//    val user = DemoUser()
//    user.name = "nchoan142"
//    user.email = "nchoan.tt32@gmail.com"
//    user.age = 26
//    val code = user.excuteAction()
//    handleStatusCode(code)

    DemoUser().
        run {
            name = "nchoan142"
            email = "nchoan.tt32@gmail.com"
            age = 26
            excuteAction()
    }.let(::handleStatusCode)

    with(DemoUser()) {
        name = "nchoan142"
        email = "nchoan.tt32@gmail.com"
        age = 26
        excuteAction()
    }.let(::handleStatusCode)
}