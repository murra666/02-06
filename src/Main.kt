fun main() {
    // Ввод первой цифры
    println("Введите первую цифру:")
    val firstDigit = readLine()?.toIntOrNull()

    // Ввод второй цифры
    println("Введите вторую цифру:")
    val secondDigit = readLine()?.toIntOrNull()

    // Проверка корректности ввода
    if (firstDigit == null || secondDigit == null) {
        println("Ошибка: необходимо ввести цифры")
        return
    }

    // Проверка, что цифры различны
    if (firstDigit == secondDigit) {
        println("Цифры должны быть различны")
        return
    }

    // Проверка, что введены именно цифры (0-9)
    if (firstDigit !in 0..9 || secondDigit !in 0..9) {
        println("Ошибка: необходимо ввести цифры от 0 до 9")
        return
    }

    // Поиск нечетного числа
    val result = findOddNumber(firstDigit, secondDigit)

    // Вывод результата
    if (result != null) {
        println("Результат: $result")
    } else {
        println("Создать нечетное число невозможно")
    }
}

fun findOddNumber(digit1: Int, digit2: Int): Int? {
    // Пробуем составить число из двух цифр
    val number1 = digit1 * 10 + digit2
    val number2 = digit2 * 10 + digit1

    // Проверяем, является ли какое-либо из чисел нечетным
    if (number1 % 2 != 0) {
        return number1
    } else if (number2 % 2 != 0) {
        return number2
    }

    return null
}