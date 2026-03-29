package day4

import kotlin.reflect.KProperty

class StringDelegate {
    private var value: String = ""

    operator fun getValue(thisRef: Any?, property: KProperty<*>): String {
        println("Getting value of '${property.name}'")
        return "Hello world! $value"
    }

    operator fun setValue(thisRef: Any?, property: KProperty<*>, newValue: String) {
        println("Setting value of '${property.name}' to '$newValue'")
        value = newValue
    }
}

class Example {
    var name: String by StringDelegate()
}

fun main() {
    val ex = Example()
    ex.name = "Kotlin"
    println(ex.name)
}
