package characters

class Hero(
    name: String,
    var gender: String = "Неизвестный",
    var role: String = "Неизвестный",
    var level: Int = 1,
    element: String = "Неизвестный",
    hp: Int = 100,
    var mp: Int = 50,
    val experience: Int = 0
) : GameCharacter(name, hp, element)