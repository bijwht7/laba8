package src.world

import world.Mission

class SpecialOperation (
    title: String,
    reward: Int,
    val requiredClearance: Int,
    val isCovert: Boolean
) : Mission(title, reward){

    fun showRewand(){
        println("требуемый доступ: $requiredClearance")
        println("зежим скрытности: ${if (isCovert)"совершенно секретно" else "обычный"}")
    }
}

