package world

class Contract(
    title: String,
    val clientName: String,
    val taskDescription: String,
    val isUrgent: Boolean = false,
    reward: Int
) :Mission(title, reward){
    fun printContractInfo() {
        println("Заказчик: $clientName")
        println("Задача: $taskDescription")
        println("Награда: $reward")
        println("Срочность: ${if (isUrgent) "Срочно!" else "Обычный контракт"}")
    }
}