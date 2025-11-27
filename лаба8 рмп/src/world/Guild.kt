//package world
//
//fun main(questType: Any) {
//    val escortQuest = Quest(
//        title = "Сопроводи торговца до деревни",
//        duration = 4,
//        reward = 120,
//        difficulty = "Средний",
//        questType = QuestType.ESCORT
//    )
//    escortQuest.printInfo()
////    val quest = world.Quest("Oxota", 2, 3400, "easy")
////    quest.printInfo()
////    val quest1 = world.Quest(title = "Побег из замка", duration = 5, reward = 700, difficulty = "Сложный")
////    quest1.printInfo()
////    println("Квест сложный? ${quest1.isHard()}")
////    val quest3 = world.Quest(title = "Охота", duration = 2, reward = 300, difficulty = "Средний")
////    println (quest3.goldPerHour())
////    val quest2 = world.Quest(title = "Рыбалка", duration = 0, reward = 500, difficulty = "Лёгкий")
////    println (quest2.goldPerHour())
////    val quest = world.Quest("поиск артефакта", 3, 800, "средний")
////    val contract = Contract("защита каравана", "гильдия купцов", "Охрана груза", 1200)
////    val specialOp = SpecialOperation("операция 'тень'", 2500, 2, true)
////    println("информация  о квесте:")
////    println("название: ${quest.title}, награда: ${quest.reward}")
////
////    println("\nинформация о контракте:")
////    println("название: ${contract.title}, заказчик: ${contract.clientName}")
////
////    println("\nинформация о спецоперации:")
////    println("название: ${specialOp.title}")
////    specialOp.showRewand()
//
//    val quest2 = Quest(
//        title = "Исследовать древние руины",
//        duration = 6,
//        reward = 200,
//        difficulty = "Высокий",
//        questType = QuestType.EXPLORE
//    )
//
//    val quest3 = Quest(
//        title = "Доставить посылку в соседний город",
//        duration = 2,
//        reward = 80,
//        difficulty = "Лёгкий",
//        questType = QuestType.DELIVERY
//    )
//    val quest4 = Quest(
//        title = "Уничтожить гоблинов в пещере",
//        duration = 3,
//        reward = 150,
//        difficulty = "Средний",
//        questType = QuestType.ELIMINATION
//    )
//    val quest5 = Quest(
//        title = "Исследовать загадочный лес",
//        duration = 5,
//        reward = 180,
//        difficulty = "Средний",
//        questType = QuestType.EXPLORE
//    )
//
//    escortQuest.describe()
//    println()
//    quest2.describe()
//    println()
//
//    quest3.printInfo()
//    quest4.printInfo()
//    quest5.printInfo()

//    val allQuests = listOf(escortQuest, quest2, quest3, quest4, quest5)
//    showOnlyExploreQuests(allQuests)
//}