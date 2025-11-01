package transport

class Teleport(
    name: String = "Телепорт",
    speed: Int = 1000,
    capacity: Int = 1
) : Transport(name, speed, capacity) {

    override fun describe() {
        println("$name: мгновенная скорость, вмещает $capacity персонажей (телепорт)")
    }

    override fun move() {
        println("$name мгновенно перемещается в другое место")
    }

    override fun specialAbility() {
        println("$name нужна мана для активации, мгновенное перемещение")
    }
}