fun main(){
    val unreadCount = 5
    val readCount =100
    print("У вас ${unreadCount + readCount} сообщений.")
    val a = 10//5
    val b = 3//2
    print("Введите первое число: ")
    val num1 = readln().toInt()
    print("Введите второе число: ")
    val num2 = readln().toInt()
    println("Сумма: ${a + b}")
    println("Разность: ${a - b}")
    println("Произведение: ${a * b}")
    println("Частное: ${a / b}")
    println("Остаток: ${a % b}")

    println("Сумма: ${num1 + num2}")
    println("Разность: ${num1 - num2}")
    println("Произведение: ${num1 * num2}")
    println("Частное: ${num1 / num2}")
    println("Остаток: ${num1 % num2}")

    var count: Int = 10
    count++
    println("После инкремента: $count")
    count--
    println("После декремента: $count")

    print("Введите общее количество секунд: ")
    val totalSeconds = readln().toInt()

    val hours = totalSeconds / 3600
    val minutes = totalSeconds % 3600 / 60
    val seconds = totalSeconds % 3600 % 60

    println("$hours ч $minutes мин $seconds сек")

    print("Введите температуру в °F: ")
    val fahrenheit = readln().toDouble()
    val celsius = (fahrenheit - 32) * (5.0 / 9.0)
    println("$fahrenheit°F = $celsius°C")
}