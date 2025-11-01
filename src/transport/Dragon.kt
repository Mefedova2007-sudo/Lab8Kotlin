package transport

class Dragon(
    name: String = "Дракон",
    speed: Int = 120,
    capacity: Int = 3
) : Transport(name, speed, capacity) {

    override fun describe() {
        println("$name: скорость $speed, вмещает $capacity персонажей (дракон)")
    }

    override fun move() {
        println("$name летит высоко над землёй")
    }

    override fun specialAbility() {
        println("$name дышит огнём и перевозит героя по воздуху")
    }
}