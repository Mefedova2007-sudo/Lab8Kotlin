package artifact

class Relic(
    name: String,
    power: Int,
    rarity: String,
    val origin: String,
    var charges: Int
) : MagicItem(name, power, rarity) {

    override fun describe() {
        println("$name: сила $power, редкость $rarity, происхождение: $origin, заряды: $charges")
    }

    override fun use(): String {
        if (charges > 0) {
            charges--
            return "$name использован! Осталось зарядов: $charges"
        } else {
            return "$name не имеет зарядов!"
        }
    }
}