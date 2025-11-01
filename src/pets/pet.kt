package pets

import kotlin.math.max

open class pet(
    val maxHealth: Int,
    val name: String,
    val speed: Int
) {
    open fun describe() {
        println("Имя: $name / Здоровье: $maxHealth / Скорость: $speed")
    }
    open fun makeSound() {
        println("$name издает звуки!")
    }
}