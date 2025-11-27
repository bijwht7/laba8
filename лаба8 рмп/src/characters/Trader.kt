package characters
import world.Quest
import world.QuestType

class Trader(
    val name: String,
    private val quests: MutableList<Quest> = mutableListOf()
) {

    fun showAvailableQuests() {
        println("Доступные квесты от $name:")
        if (quests.isEmpty()) {
            println("  Нет доступных квестов")
        } else {
            quests.forEachIndexed { index, quest ->
                println("  ${index + 1}. ${quest.title} (${quest.questType.description}) - Награда: ${quest.reward} золота")
            }
        }
    }

    fun giveQuest(index: Int): Quest? {
        return if (index - 1 in quests.indices) {
            quests[index - 1]
        } else {
            null
        }
    }

    fun addQuest(quest: Quest) {
        quests.add(quest)
        println("Квест '${quest.title}' добавлен в список $name.")
    }

    fun removeQuest(index: Int): Quest? {
        return if (index - 1 in quests.indices) {
            val removedQuest = quests.removeAt(index - 1)
            println("Квест '${removedQuest.title}' удален из списка $name.")
            removedQuest
        } else {
            println("Некорректный индекс квеста")
            null
        }
    }

    fun start() {
        val scanner = java.util.Scanner(System.`in`)

        while (true) {
            println("\n=== МЕНЮ ТОРГОВЦА $name ===")
            println("1 - Добавить квест")
            println("2 - Показать все квесты")
            println("3 - Взять квест (удалить из списка)")
            println("0 - Выйти")
            print("Ваш выбор: ")

            when (scanner.nextLine()) {
                "1" -> addQuestInteractive(scanner)
                "2" -> showAvailableQuests()
                "3" -> takeQuestInteractive(scanner)
                "0" -> {
                    println("Выход из меню торговца.")
                    break
                }
                else -> println("Некорректный ввод. Попробуйте снова.")
            }
        }
    }

    private fun addQuestInteractive(scanner: java.util.Scanner) {
        println("\n--- Добавление нового квеста ---")
        print("Введите название квеста: ")
        val title = scanner.nextLine()

        print("Введите длительность (часы): ")
        val duration = scanner.nextLine().toIntOrNull() ?: 1

        print("Введите награду (золото): ")
        val reward = scanner.nextLine().toIntOrNull() ?: 0

        print("Введите сложность: ")
        val difficulty = scanner.nextLine()

        println("Доступные типы квестов:")
        QuestType.values().forEachIndexed { index, type ->
            println("  ${index + 1}. ${type.description}")
        }
        print("Введите номер типа квеста: ")
        val typeIndex = scanner.nextLine().toIntOrNull() ?: 1

        val questType = if (typeIndex - 1 in QuestType.values().indices) {
            QuestType.values()[typeIndex - 1]
        } else {
            QuestType.DELIVERY
        }

        val newQuest = Quest(title, duration, reward, difficulty, questType)
        addQuest(newQuest)
    }

    private fun takeQuestInteractive(scanner: java.util.Scanner) {
        showAvailableQuests()
        if (quests.isNotEmpty()) {
            print("Введите номер квеста для взятия: ")
            val num = scanner.nextLine().toIntOrNull()
            if (num == null || num !in 1..quests.size) {
                println("Некорректный номер.")
            } else {
                val takenQuest = removeQuest(num)
                takenQuest?.let {
                    println("Вы успешно взяли квест: '${it.title}'")
                    it.describe()
                }
            }
        }
    }
}