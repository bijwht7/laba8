package world

enum class QuestType(val description: String) {
    DELIVERY("Доставка предметов"),
    ELIMINATION("Устранение противника"),
    ESCORT("Сопровождение пресонажа"),
    EXPLORE("Исследование новой территории"),
    BOSSFIGHT("Битва с боссом")
}