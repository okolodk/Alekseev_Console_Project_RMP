fun readDouble(prompt: String): Double {
    while (true) {
        print(prompt)
        val input = readln().trim()
        try {
            return input.toDouble()
        } catch (e: NumberFormatException) {
            println("Это не число. Попробуйте снова.")
        }
    }
}

fun showMenu() {
    println("\n=== Векторный калькулятор ===")
    println("1. Работать с 2D-векторами")
    println("2. Работать с 3D-векторами")
    println("0. Выйти")
    print("Выберите пункт: ")
}

fun workWith2D() {
    println("\n--- 2D Векторы ---")
    val x1 = readDouble("Введите x первого вектора: ")
    val y1 = readDouble("Введите y первого вектора: ")
    val v1 = Vector2D(x1, y1)

    val x2 = readDouble("Введите x второго вектора: ")
    val y2 = readDouble("Введите y второго вектора: ")
    val v2 = Vector2D(x2, y2)

    println("\nРезультаты:")
    println("Первый вектор: $v1, длина = ${v1.magnitude()}")
    println("Второй вектор: $v2, длина = ${v2.magnitude()}")
    println("Сумма: ${v1.add(v2)}")
    println("Разность: ${v1.subtract(v2)}")
    println("Скалярное произведение: ${v1.dot(v2)}")
    println("Векторное (псевдоскалярное) произведение: ${v1.cross(v2)}")
    println("Нормализованный первый: ${v1.normalize()}")
    println("Нормализованный второй: ${v2.normalize()}")
}

fun workWith3D() {
    println("\n--- 3D Векторы ---")
    val x1 = readDouble("Введите x первого вектора: ")
    val y1 = readDouble("Введите y первого вектора: ")
    val z1 = readDouble("Введите z первого вектора: ")
    val v1 = Vector3D(x1, y1, z1)

    val x2 = readDouble("Введите x второго вектора: ")
    val y2 = readDouble("Введите y второго вектора: ")
    val z2 = readDouble("Введите z второго вектора: ")
    val v2 = Vector3D(x2, y2, z2)

    println("\nРезультаты:")
    println("Первый вектор: $v1")
    println("Его длина: ${v1.magnitude()}")
    println("Второй вектор: $v2")
    println("Его длина: ${v2.magnitude()}")
    println("Сумма: ${v1.add(v2)}")
    println("Разность: ${v1.subtract(v2)}")
    println("Скалярное произведение: ${v1.dot(v2)}")
    println("Векторное произведение: ${v1.cross(v2)}")
    println("Нормализованный первый: ${v1.normalize()}")
    println("Нормализованный второй: ${v2.normalize()}")
}

fun main() {
    while (true) {
        showMenu()
        val choice = readLine()?.trim()
        when (choice) {
            "1" -> workWith2D()
            "2" -> workWith3D()
            "0" -> {
                println("До свидания!")
                break
            }
            else -> println("Неверный выбор. Введите 0, 1 или 2.")
        }
    }
}