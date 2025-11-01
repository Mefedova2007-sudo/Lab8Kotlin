package characters

open class Enemy(
    name: String,
    hp: Int = 100,
    element: String = "Неизвестный"
) : GameCharacter(name, hp, element) {

    fun takeDamage(amount: Int) {
        hp -= amount
        if (hp < 0) hp = 0
        println("$name получает $amount урона!")
        println("Осталось HP врага: $hp")
    }

    fun getThreatLevel(): String {
        return when {
            hp > 200 -> "Высокий"
            hp > 100 -> "Средний"
            else -> "Низкий"
        }
    }

    fun isStrong(): Boolean {
        return hp > 150
    }
}