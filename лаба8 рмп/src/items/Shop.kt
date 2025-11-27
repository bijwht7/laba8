package items

import world.Contract

fun main(reward: Int) {
    val sword = Item(name = "Меч", price = 45000)
    val potion = Item(name = "Зелье маны", price = 350)
    sword.displayInfo()
    potion.displayInfo()
    val con = Contract("Торговец Грам", "Сопровождение каравана", 1500.toString(), reward = reward)
    con.printContractInfo()
    val con1 = Contract("Безымянный", "Уничтожить крыс в подвале", 100.toString(), reward = reward)
    con1.printContractInfo()
}