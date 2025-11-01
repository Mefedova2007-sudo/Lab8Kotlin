package pets

fun main() {
//    val Wolf = wolf()
//    println(Wolf.packSize)
    val pets = listOf(
        Wolf(name = "волчара"),
        Cat(name = "мася"),
        Eagle(name = "скайвинд"),
        Bear(name = "балу")
    )
    for (pet in pets) {
        pet.makeSound()
        pet.describe()
        println()

    }
}