package transport

fun main() {
    val transports = listOf<Transport>(
        Horse(),
        Dragon(name = "Огненный дракон"),
        Boat(name = "Быстрая лодка"),
        Teleport()
    )

    println("=== Система транспорта ===")
    for (transport in transports) {
        transport.describe()
        transport.move()
        transport.specialAbility()
        println()
    }
}