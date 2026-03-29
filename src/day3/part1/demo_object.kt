package day3.part1

object User {
    private var count = 0

    init {
        println("$this: User is initialized")
    }

    fun registerUser(user: String) {
        count++
        println("$this: User $user registered. Total Users: $count")
    }

    fun getUsersCount(): Int {
        return count
    }
}

interface IUser {
    fun registerUser(user: String)
    fun getUsersCount(): Int
}

class DefaultUser: IUser {
    init {
        println("$this: User is initialized")
    }
    override fun registerUser(user: String) {
        println()
    }

    override fun getUsersCount(): Int {
        return User.getUsersCount()
    }

}

fun useIUser(user: IUser) {
    user.registerUser("User")
}

fun main() {
//    repeat(5) {
//        User.registerUser("NCHoan $it")
//    }
}

