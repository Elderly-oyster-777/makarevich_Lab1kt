fun main() {
    print("Введите ваше имя: ")
    val name = readln()
    print("Введите ваш возраст: ")
    val age = readln().toInt()
    println("Через 5 лет вам будет ${age + 5} лет.")
}