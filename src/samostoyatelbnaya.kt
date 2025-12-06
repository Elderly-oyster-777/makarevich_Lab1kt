fun main() {
    val favoriteGame = "The Witcher 3"
    val favoriteNumber = 7
    val piValue = 3.14159
    val favoriteLetter = 'K'

    println("Любимая игра: $favoriteGame")
    println("Любимая цифра: $favoriteNumber")
    println("Значение π: $piValue")
    println("Любимая буква: $favoriteLetter")

    val pi = 3.14
    val radius = 5
    // Площадь будет Int, так как radius — Int
    val area = pi * radius * radius
    println("Площадь круга: $area") // Результат будет Double

    print("Введите имя: ")
    val name = readln()
    print("Введите год рождения: ")
    val birthYear = readln().toInt()
    val age = 2025 - birthYear
    println("$name, вам $age лет")

    print("Введите первое число: ")
    val num1 = readln().toInt()
    print("Введите второе число: ")
    val num2 = readln().toInt()

    println("$num1 + $num2 = ${num1 + num2}")
    println("$num1 - $num2 = ${num1 - num2}")
    println("$num1 * $num2 = ${num1 * num2}")

    print("Введите трехзначное число: ")
    val number = readln().toInt()
    val sum = (number / 100) + (number / 10 % 10) + (number % 10)
    println("Сумма цифр: $sum")

    print("Введите разделитель: ")
    val delimiter = readln()
    print("Введите первую строку: ")
    val str1 = readln()
    print("Введите вторую строку: ")
    val str2 = readln()
    print("Введите третью строку: ")
    val str3 = readln()

    println("$str1$delimiter$str2$delimiter$str3")

    print("Введите первое число: ")
    val num6 = readln().toInt()
    println(num6)
    println(num6 + 1)
    println(num6 + 2)

    print("Введите трехзначное число: ")
    val number6 = readln().toInt()
    val reversed = (number6 % 10) * 100 + (number6 / 10 % 10) * 10 + (number6 / 100)
    println("Перевернутое число: $reversed")

    print("Введите натуральное число: ")
    val number3 = readln().toInt()
    val hundreds = number3 / 100 % 10
    println("Число сотен: $hundreds")
}