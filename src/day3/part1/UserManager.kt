package day3.part1

object UserManager {
    private var count: Int = 0

    init {
        println("$this: UserManager is initialized")
    }

    fun registerUser(id: Int, name: String) {
        count++
        println("User $name registered. Total users: $count")
    }

    fun getUserCount(): Int {
        return count
    }
}

fun main() {
    UserManager.registerUser(id = 1, name = "Alice")
    UserManager.registerUser(id = 2, name = "Blice")
    UserManager.registerUser(id = 3, name = "Clice")

//    useIUserManager(DefaultUserManager())

    // object: IUserManager là Object Expression
    // Not singleton <=> Java new anonymous class
    useIUserManager(object: IUserManager {
        override fun registerUser(id: Int, name: String) {
            TODO("Not yet implemented")
        }

        override fun getUserCount(): Int {
            TODO("Not yet implemented")
        }

    })
}

class DefaultUserManager : IUserManager {
    override fun registerUser(id: Int, name: String) {
        TODO("Not yet implemented")
    }

    override fun getUserCount(): Int {
        TODO("Not yet implemented")
    }

}

interface IUserManager {
    fun registerUser(id: Int, name: String)
    fun getUserCount(): Int
}

fun useIUserManager(userManager: IUserManager) {
    userManager.registerUser(id = 1, name = "Alice")
    userManager.registerUser(id = 2, name = "Blice")
    userManager.registerUser(id = 3, name = "Clice")
    println("Total users: ${userManager.getUserCount()}")
}