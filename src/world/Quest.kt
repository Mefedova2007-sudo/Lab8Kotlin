package world
class Quest(
    title: String,
    val duration: Int,
    reward: Int,
    val difficulty: String,
    val questType: QuestType
) : Mission(title, reward) {
    override fun describe(){
        println("Квест '$title' на $duration часов, сложность: $difficulty, награда: $reward злотых")
        println("Тип квеста: ${questType.description}")
    }
    fun printInfo() {
        println("Назва квеста: $title")
        println("Тип квеста: ${questType.description}")
        println("Время выполнения: $duration")
        println("Награда: $reward злотых")
        println("Уровень сложности: $difficulty")
    }
    fun goldPerHour(): Int {
        require(duration >= 0) { "длительность не может быть отрицательной" }
        return if (duration == 0) 0 else reward / duration
    }
    fun isHard(): Boolean {
        return difficulty.lowercase() == "сложный"
    }
}