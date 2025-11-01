package world

fun main() {

//    val quest = Quest(
//        title = "поиск артефакта",
//        duration = 3,
//        reward = 800,
//        difficulty = "средний",
//    )
    val escortQuest = Quest(
        title = "Сопрводи торговца до деревени",
        4,
        120,
        "Средний",
        questType = QuestType.ESCORT
    )
    escortQuest.printInfo()
    val contract = Contract(
        title = "защита каравана",
        clientName = "гильдия купцов",
        taskDescription = "охрана груза",
        reward = 1200
    )
    val specialOp = SpecialOperation(
        title = "операция 'Тень'",
        reward = 2500,
        requiredClearance = 2,
        isCovert = true
    )
//    println("Информация о квесте:")
//    println("название: ${quest.title}, награда: ${quest.reward}")
    println("\nИнформация о контракте:")
    println("Название: ${contract.title}, Заказчик: ${contract.clientName}")
    println("\nИнформация о спецоперации:")
    println("Название: ${specialOp.title}")
    specialOp.showReward()
}
