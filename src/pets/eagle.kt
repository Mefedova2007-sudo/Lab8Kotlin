package pets

class Eagle(name: String): pet(name = name, maxHealth = 50, speed = 350) {

    val flightHeight: Int = 0
    override fun makeSound() {
        println("Орёл")
    }
}