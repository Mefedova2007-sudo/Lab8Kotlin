package characters
import world.Quest
import world.QuestType
fun main() {
    val trader=Trader(name = "Ральф")
    trader.addQuest (Quest (title = "Собрать травы", duration = 2, reward=50, difficulty = "Лёгкий", QuestType.DELIVERY))
    trader.addQuest (Quest (title = "Убить волков", duration = 3, reward = 100, difficulty ="Cредний", QuestType.ELIMINATION))
    trader.showAvailableQuests()
    val selectedQuest=trader.giveQuest (index = 1)
    selectedQuest.describe()
}
//fun main() {
//    val blacksmith = NPC(name = "Кузнец Ульфрик", hasQuest = true)
//    println(blacksmith.giveQuest())
//    blacksmith.trade()
//    val dragon = Boss(
//        name = "Алдуин",
//        hp = 500,
//        element = "Огонь",
//        phaseCount = 4,
//        isFinalBoss = true
//    )
//    dragon.startPhase(phaseNumber = 2)
//    println(dragon.dropLoot())
//    dragon.takeDamage(amount = 150)
//    println("\n=== Демонстрация приведения типов ===")
//    val enemy: GameCharacter = Enemy(name = "Джин", hp = 100)
//    val hero: GameCharacter = Hero(name = "Наруто")
//    val npc: GameCharacter = NPC(name = "Торговец")
//    (enemy as Enemy).takeDamage(amount = 20)
//    enemy.takeDamage(amount = 30)
//    println("Имя врага: ${enemy.name}")
//    println("Уровень угрозы: ${enemy.getThreatLevel()}")
//}