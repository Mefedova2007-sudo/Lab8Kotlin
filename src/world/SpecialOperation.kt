package world

class SpecialOperation(
    title: String,
    reward: Int,
    val requiredClearance: Int,
    val isCovert: Boolean
) : Mission(title, reward) {

    override fun describe() {
        val mode = if (isCovert) "секретно" else "открыто"
        println("спецоперация '$title' / уровень допуска: $requiredClearance / режим: $mode / награда: $reward")
    }

    fun showReward() {
        println("требуемый допуск: $requiredClearance")
        println("режим секретности: ${if (isCovert) "совершенно секретно" else "обычный"}")
    }
}