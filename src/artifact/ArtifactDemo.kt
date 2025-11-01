package artifact

fun main() {
    val artifacts = listOf<MagicItem>(
        Weapon(
            name = "Меч пламени",
            power = 50,
            rarity = "Epic",
            damageType = "огонь",
            isTwoHanded = false
        ),
        Potion(
            name = "Зелье здоровья",
            power = 30,
            rarity = "Common",
            effectDuration = 60,
            isConsumable = true
        ),
        Relic(
            name = "Око дракона",
            power = 80,
            rarity = "Legendary",
            origin = "древнее эльфийское",
            charges = 3
        )
    )

    println("=== Магические артефакты ===")
    for (artifact in artifacts) {
        artifact.describe()
        println("Использование: ${artifact.use()}")
        println()
    }
}