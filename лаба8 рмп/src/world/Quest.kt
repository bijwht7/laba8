package world

class Quest(
    title: String,
    val duration: Int,
    reward: Int,
    val difficulty: String,
    val questType: QuestType // новое поле
) : Mission(title, reward) {

    override fun describe() {
        println("Квест '$title' на $duration часов, сложность: $difficulty, награда: $reward золотых")
        println("Тип квеста: ${questType.description}")
    }

    fun printInfo() {
        println("Название квеста: $title")
        println("Тип квеста: ${questType.description}")
        println("Время выполнения: $duration ч.")
        println("Награда: $reward золотых")
        println("Уровень сложности: $difficulty")
    }

    fun showOnlyExploreQuests(quests: List<Quest>) {
        println("=== КВЕСТЫ ТИПА EXPLORE ===")
        val exploreQuests = quests.filter { it.questType == QuestType.EXPLORE }
        if (exploreQuests.isEmpty()) {
            println("Квестов типа EXPLORE не найдено")
        } else {
            exploreQuests.forEach { it.printInfo() }
        }
    }
}