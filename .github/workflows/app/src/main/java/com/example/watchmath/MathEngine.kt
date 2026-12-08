package com.example.watchmath

import kotlin.math.abs
import kotlin.math.sqrt

fun gcd(a: Int, b: Int): Int {
    var x = abs(a)
    var y = abs(b)

    while (y != 0) {
        val temp = y
        y = x % y
        x = temp
    }

    return if (x == 0) 1 else x
}

fun gcd(a: Int, b: Int, c: Int): Int {
    return gcd(gcd(a, b), c)
}

fun lcm(a: Int, b: Int): Int {
    if (a == 0 || b == 0) {
        return 0
    }

    return abs(a * b) / gcd(a, b)
}

fun formatNumber(value: Double): String {
    val rounded = Math.round(value * 1000.0) / 1000.0

    return if (rounded == Math.floor(rounded)) {
        rounded.toLong().toString()
    } else {
        rounded.toString()
    }
}

data class LinPoly(val a: Int, val b: Int) {
    fun add(other: LinPoly): LinPoly {
        return LinPoly(a + other.a, b + other.b)
    }

    fun subtract(other: LinPoly): LinPoly {
        return LinPoly(a - other.a, b - other.b)
    }

    fun multiplyByNumber(number: Int): LinPoly {
        return LinPoly(a * number, b * number)
    }

    override fun toString(): String {
        val xPart = when (a) {
            0 -> ""
            1 -> "x"
            -1 -> "-x"
            else -> a.toString() + "x"
        }

        return when {
            a == 0 -> b.toString()
            b == 0 -> xPart
            b > 0 -> xPart + " + " + b
            else -> xPart + " - " + abs(b)
        }
    }
}

data class Rational(val numerator: LinPoly, val denominator: Int) {
    init {
        require(denominator != 0) {
            "Знаменатель не может быть 0"
        }
    }

    fun reduce(): Rational {
        val divisor = gcd(
            abs(numerator.a),
            abs(numerator.b),
            abs(denominator)
        )

        var newDenominator = denominator / divisor
        var newNumerator = LinPoly(
            numerator.a / divisor,
            numerator.b / divisor
        )

        if (newDenominator < 0) {
            newDenominator = -newDenominator
            newNumerator = LinPoly(
                -newNumerator.a,
                -newNumerator.b
            )
        }

        return Rational(newNumerator, newDenominator)
    }

    override fun toString(): String {
        val reduced = reduce()
        val numeratorText = reduced.numerator.toString()

        return if (reduced.denominator == 1) {
            numeratorText
        } else {
            "(" + numeratorText + ")/" + reduced.denominator
        }
    }
}

data class Fraction(val numerator: Int, val denominator: Int) {
    init {
        require(denominator != 0) {
            "Знаменатель не может быть 0"
        }
    }

    fun reduce(): Fraction {
        val divisor = gcd(abs(numerator), abs(denominator))

        var newNumerator = numerator / divisor
        var newDenominator = denominator / divisor

        if (newDenominator < 0) {
            newNumerator = -newNumerator
            newDenominator = -newDenominator
        }

        return Fraction(newNumerator, newDenominator)
    }

    override fun toString(): String {
        val reduced = reduce()

        return if (reduced.denominator == 1) {
            reduced.numerator.toString()
        } else {
            reduced.numerator.toString() + "/" + reduced.denominator.toString()
        }
    }
}

object MathEngine {

    fun fractionSteps(
        numerator1: Int,
        denominator1: Int,
        numerator2: Int,
        denominator2: Int,
        operation: String
    ): String {
        require(denominator1 != 0 && denominator2 != 0) {
            "Знаменатель не может быть 0"
        }

        val commonDenominator = lcm(denominator1, denominator2)
        val newNumerator1 = numerator1 * (commonDenominator / denominator1)
        val newNumerator2 = numerator2 * (commonDenominator / denominator2)

        var resultNumerator = 0
        var resultDenominator = 1

        if (operation == "+") {
            resultNumerator = newNumerator1 + newNumerator2
            resultDenominator = commonDenominator
        }

        if (operation == "-") {
            resultNumerator = newNumerator1 - newNumerator2
            resultDenominator = commonDenominator
        }

        if (operation == "×") {
            resultNumerator = numerator1 * numerator2
            resultDenominator = denominator1 * denominator2
        }

        if (operation == "÷") {
            require(numerator2 != 0) {
                "Нельзя делить на 0"
            }

            resultNumerator = numerator1 * denominator2
            resultDenominator = denominator1 * numerator2
        }

        val result = Fraction(resultNumerator, resultDenominator).reduce()

        val steps = mutableListOf<String>()
        steps.add("Исходные дроби:")
        steps.add(numerator1.toString() + "/" + denominator1)
        steps.add(numerator2.toString() + "/" + denominator2)

        if (operation == "+" || operation == "-") {
            steps.add("Общий знаменатель: " + commonDenominator)
            steps.add("Первая дробь: " + newNumerator1 + "/" + commonDenominator)
            steps.add("Вторая дробь: " + newNumerator2 + "/" + commonDenominator)
            steps.add("Действие: " + newNumerator1 + " " + operation + " " + newNumerator2)
        }

        if (operation == "×") {
            steps.add("Умножаем числители и знаменатели")
        }

        if (operation == "÷") {
            steps.add("Деление заменяем умножением на обратную дробь")
        }

        steps.add("Результат: " + result.toString())

        return steps.joinToString("\n")
    }

    fun rationalXSteps(
        a: Int,
        b: Int,
        c: Int,
        d: Int,
        e: Int,
        f: Int,
        operation: String
    ): String {
        require(c != 0 && f != 0) {
            "Знаменатель не может быть 0"
        }

        val firstNumerator = LinPoly(a, b)
        val secondNumerator = LinPoly(d, e)

        val commonDenominator = lcm(c, f)

        val firstNewNumerator = firstNumerator.multiplyByNumber(
            commonDenominator / c
        )

        val secondNewNumerator = secondNumerator.multiplyByNumber(
            commonDenominator / f
        )

        val resultNumerator = if (operation == "+") {
            firstNewNumerator.add(secondNewNumerator)
        } else {
            firstNewNumerator.subtract(secondNewNumerator)
        }

        val result = Rational(resultNumerator, commonDenominator).reduce()

        val steps = mutableListOf<String>()
        steps.add("Исходные выражения:")
        steps.add("(" + firstNumerator.toString() + ")/" + c)
        steps.add("(" + secondNumerator.toString() + ")/" + f)
        steps.add("Общий знаменатель: " + commonDenominator)
        steps.add("Первое выражение: (" + firstNewNumerator.toString() + ")/" + commonDenominator)
        steps.add("Второе выражение: (" + secondNewNumerator.toString() + ")/" + commonDenominator)
        steps.add("Действие: " + operation)
        steps.add("Результат: " + result.toString())

        return steps.joinToString("\n")
    }

    fun linearSteps(a: Int, b: Int, c: Int, d: Int): String {
        val leftA = a - c
        val rightB = d - b

        val steps = mutableListOf<String>()
        steps.add("Уравнение: " + a + "x + " + b + " = " + c + "x + " + d)
        steps.add("Переносим x влево, числа вправо:")
        steps.add(leftA.toString() + "x = " + rightB)

        if (leftA == 0) {
            if (rightB == 0) {
                steps.add("x — любое число")
            } else {
                steps.add("Решений нет")
            }
        } else {
            val x = rightB.toDouble() / leftA.toDouble()
            steps.add("Делим обе части на " + leftA)
            steps.add("x = " + formatNumber(x))
        }

        return steps.joinToString("\n")
    }

    fun quadraticSteps(a: Int, b: Int, c: Int): String {
        if (a == 0) {
            return linearSteps(b, c, 0, 0)
        }

        val discriminant = b * b - 4 * a * c

        val steps = mutableListOf<String>()
        steps.add("Уравнение: " + a + "x² + " + b + "x + " + c + " = 0")
        steps.add("D = b² - 4ac")
        steps.add("D = " + b + "² - 4 × " + a + " × " + c)
        steps.add("D = " + discriminant)

        if (discriminant > 0) {
            val x1 = (-b.toDouble() + sqrt(discriminant.toDouble())) / (2 * a)
            val x2 = (-b.toDouble() - sqrt(discriminant.toDouble())) / (2 * a)

            steps.add("D > 0, значит два корня")
            steps.add("x₁ = " + formatNumber(x1))
            steps.add("x₂ = " + formatNumber(x2))
        } else if (discriminant == 0) {
            val x = -b.toDouble() / (2 * a)

            steps.add("D = 0, значит один корень")
            steps.add("x = " + formatNumber(x))
        } else {
            steps.add("D < 0, значит действительных корней нет")
        }

        return steps.joinToString("\n")
    }

    fun systemSteps(
        a1: Int,
        b1: Int,
        c1: Int,
        a2: Int,
        b2: Int,
        c2: Int
    ): String {
        val determinant = a1 * b2 - a2 * b1

        val steps = mutableListOf<String>()
        steps.add("Система:")
        steps.add(a1.toString() + "x + " + b1 + "y = " + c1)
        steps.add(a2.toString() + "x + " + b2 + "y = " + c2)
        steps.add("Метод Крамера")

        if (determinant == 0) {
            steps.add("Главный определитель равен 0")
            steps.add("Единственного решения нет")
            return steps.joinToString("\n")
        }

        val determinantX = c1 * b2 - c2 * b1
        val determinantY = a1 * c2 - a2 * c1

        val x = determinantX.toDouble() / determinant.toDouble()
        val y = determinantY.toDouble() / determinant.toDouble()

        steps.add("D = " + determinant)
        steps.add("Dx = " + determinantX)
        steps.add("Dy = " + determinantY)
        steps.add("x = " + formatNumber(x))
        steps.add("y = " + formatNumber(y))
        steps.add("Ответ: x = " + formatNumber(x) + ", y = " + formatNumber(y))

        return steps.joinToString("\n")
    }

    fun formulaSteps(type: String, a: Int, b: Int): String {
        val steps = mutableListOf<String>()

        if (type == "square_sum") {
            val result = a * a + 2 * a * b + b * b

            steps.add("(a + b)² = a² + 2ab + b²")
            steps.add("a = " + a + ", b = " + b)
            steps.add("= " + result)
        }

        if (type == "square_difference") {
            val result = a * a - 2 * a * b + b * b

            steps.add("(a - b)² = a² - 2ab + b²")
            steps.add("a = " + a + ", b = " + b)
            steps.add("= " + result)
        }

        if (type == "difference_of_squares") {
            val result = (a + b) * (a - b)

            steps.add("(a + b)(a - b) = a² - b²")
            steps.add("a = " + a + ", b = " + b)
            steps.add("= " + result)
        }

        if (type == "cube_sum") {
            val result = a * a * a + 3 * a * a * b + 3 * a * b * b + b * b * b

            steps.add("(a + b)³ = a³ + 3a²b + 3ab² + b³")
            steps.add("a = " + a + ", b = " + b)
            steps.add("= " + result)
        }

        if (type == "cube_difference") {
            val result = a * a * a - 3 * a * a * b + 3 * a * b * b - b * b * b

            steps.add("(a - b)³ = a³ - 3a²b + 3ab² - b³")
            steps.add("a = " + a + ", b = " + b)
            steps.add("= " + result)
        }

        return steps.joinToString("\n")
    }
}
