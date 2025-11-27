package world

open class Mission(val title: String, val reward: Int) {
    open fun describe() {
        println("Миссия '$title', награда: $reward золотых")
    }
}