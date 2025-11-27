package pets

open class pet (
    val name: String,
    val maxHealth: Int,
    val speed: Int,
    ){
fun describe(){
    println("Питомец: $name, здоровье : $maxHealth, скорость: $speed")
}
fun makeSound(){
    println("$name подает голос.")
}
}