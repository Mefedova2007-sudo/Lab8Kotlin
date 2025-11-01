package artifact

class Potion(
    name: String,
    power: Int,
    rarity: String,
    val effectDuration: Int,
    val isConsumable: Boolean
) : MagicItem(name, power, rarity) {

    override fun describe() {
        val type = if (isConsumable) "одноразовое" else "многоразовое"
        println("$name: сила $power, редкость $rarity, длительность: $effectDuration сек ($type)")
    }

    override fun use(): String {
        return if (isConsumable) {
            "$name использовано! Эффект длится $effectDuration секунд"
        } else {
            "$name активировано! Эффект длится $effectDuration секунд (можно использовать снова)"
        }
    }
}