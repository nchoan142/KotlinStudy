package day4

import kotlin.properties.Delegates

class User {
    // observable: use to track changes => log, anlaytics, ...
    var name: String by Delegates.observable(initialValue = "no name") { prop, old, new ->
        println("$prop: $old => $new")
    }

    var age: Int by Delegates.vetoable(initialValue = 0) { prop, old, new ->
         println("Age will change from $old to $new")
        // nếu điều kiện này sai
        // biến sẽ gán giá trị của initialValue
        new >= 0
    }
}
fun main() {
    val user = User()
    user.name = "NCHoan"
    user.age = -42
    println(user.age)
    // output: 0
}