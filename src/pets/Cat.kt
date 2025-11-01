package pets

class Cat(name: String): pet(name = name, maxHealth = 80
    , speed = 100) {

    val stealthLevel: Int = 0
    override fun makeSound() {
        println("$name мяукает!")
    }

    override fun describe() {
        super.describe()
    }
}