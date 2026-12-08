package com.example.watchmath

import kotlin.math.abs
import kotlin.math.sqrt

data class LinPoly(val a: Int, val b: Int) {
    fun add(other: LinPoly): LinPoly =
        LinPoly(a + other.a, b + other.b)

    fun subtract(other: LinPoly): LinPoly =
        LinPoly(a - other.a, b - other.b)

    fun multiplyByNumber(number: Int): LinPoly =
        LinPoly(a * number, b * number)

    override fun toString(): String {
        val xPart = when (a) {
            0 -> ""
            1 -> "x"
            -1 -> "-x"
            else -> "${a}x"
        }

        return when {
            a == 0 -> b.toString()
            b == 0 -> xPart
            b > 0 -> "$xPart + $b"
            else -> "$xPart - ${abs(b)}"
        }
    }
}

data class Rational(val numerator: LinPoly, val denominator: Int) {
    init {
        require(denominator != 0) { "Знаменатель не может быть 0" }
    }

    fun reduce(): Rational {
        val gcd = gcd(abs(numerator.a), abs(numerator.b), abs(denominator))
        val divisor = if (gcd == 0) 1 else gcd
        var newDenominator = denominator / divisor

        var newNumerator = LinPoly(
            numerator.a / divisor,
            numerator.b / divisor
        )

        if (newDenominator < 0) {
            newDenominator = -newDenominator
            newNumerator = LinPoly(-newNumerator.a, -newNumerator.b)
        }

        return Rational(newNumerator, newDenominator)
    }

    override fun toString(): String {
        val reduced = reduce()
        val numeratorText = reduced.numerator.toString()

        return if (reduced.denominator == 1) {
            numeratorText
        } else {
            "($numeratorText)/${reduced.denominator}"
        }
    }
}

object MathEngine {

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
        if (a == 0 || b == 0) return 0
        return abs(a * b) / gcd(a, b)
    }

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

        val resultNumerator = when (operation) {
            "+" -> newNumerator1 + newNumerator2
            "-" -> newNumerator1 - newNumerator2
            "×" -> numerator1 * numerator2
            "÷" -> {
                require(numerator2 != 0) { "Нельзя делить на 0" }
                numerator1 * denominator2
            }
            else -> 0
        }

        val resultDenominator = when (operation) {
            "+" -> commonDenominator
            "-" -> commonDenominator
            "×" -> denominator1 * denominator2
            "÷" -> denominator1 * numerator2
            else -> 1
        }

        val result = Fraction(resultNumerator, resultDenominator).reduce()

        val steps = mutableListOf<String>()
        steps.add("Исходные дроби:")
        steps.add("$numerator1/$denominator1 и $numerator2/$denominator2")

        if (operation == "+" || operation == "-") {
            steps.add("Общий знаменатель: $commonDenominator")
            steps.add("Первая дробь: $newNumerator1/$commonDenominator")
            steps.add("Вторая дробь: $newNumerator2/$commonDenominator")
            steps.add("Действие: $newNumerator1 $operation $newNumerator2")
        }

        if (operation == "×") {
            steps.add("Умножаем числители и знаменатели:")
            steps.add("$numerator1 × $numerator2 / $denominator1 × $denominator2")
        }

        if (operation == "÷") {
            steps.add("Деление заменяем умножением на обратную дробь:")
            steps.add("$numerator1/$denominator1 × $denominator2/$numerator2")
        }

        steps.add("Результат: $result")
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

        val first = Rational(LinPoly(a, b), c)
        val second = Rational(LinPoly(d, e), f)

        val commonDenominator = lcm(c, f)
        val firstNumerator = LinPoly(a, b).multiplyByNumber(commonDenominator / c)
        val secondNumerator = LinPoly(d, e).multiplyByNumber(commonDenominator / f)

        val resultNumerator = when (operation) {
            "+" -> firstNumerator.add(secondNumerator)
            "-" -> firstNumerator.subtract(secondNumerator)
            else -> LinPoly(0, 0)
        }

        val result = Rational(resultNumerator, commonDenominator).reduce()

        val steps = mutableListOf<String>()
        steps.add("Исходные выражения:")
        steps.add("(${first.numerator})/$c и (${second.numerator})/$f")
        steps.add("Общий знаменатель: $commonDenominator")
        steps.add("Первое выражение: (${firstNumerator})/$commonDenominator")
        steps.add("Второе выражение: (${secondNumerator})/$commonDenominator")
        steps.add("Выполняем действие: $operation")
        steps.add("Результат: $result")

        return steps.joinToString("\n")
    }

    fun linearSteps(a: Int, b: Int, c: Int, d: Int): String {
        val leftA = a - c
        val rightB = d - b

        val steps = mutableListOf<String>()
        steps.add("Уравнение: ${a}x + $b = ${c}x + $d")
        steps.add("Переносим x влево, числа вправо:")
        steps.add("${leftA}x = $rightB")

        if (leftA == 0) {
            steps.add(
                if (rightB == 0) {
                    "x — любое число"
                } else {
                    "Решений нет"
                }
            )
        } else {
            val x = rightB.toDouble() / leftA
            steps.add("Делим обе части на $leftA:")
            steps.add("x = ${format(x)}")
        }

        return steps.joinToString("\n")
    }

    fun quadraticSteps(a: Int, b: Int, c: Int): String {
        if (a == 0) {
            return linearSteps(b, c, 0, 0)
        }

        val discriminant = b * b - 4 * a * c

        val steps = mutableListOf<String>()
        steps.add("Уравнение: ${a}x² + $b x + $c = 0")
        steps.add("Формула дискриминанта: D = b² - 4ac")
        steps.add("D = ${b}² - 4 × $a × $c")
        steps.add("D = $discriminant")

        if (discriminant > 0) {
            val x1 = (-b + sqrt(discriminant.toDouble())) / (2 * a)
            val x2 = (-b - sqrt(discriminant.toDouble())) / (2 * a)

            steps.add("D > 0, значит два корня")
            steps.add("x₁ = (-b + √D) / 2a")
            steps.add("x₁ = ${format(x1)}")
            steps.add("x₂ = (-b - √D) / 2a")
            steps.add("x₂ = ${format(x2)}")
        } else if (discriminant == 0) {
            val x = -b / (2.0 * a)

            steps.add("D = 0, значит один корень")
            steps.add("x = -b / 2a")
            steps.add("x = ${format(x)}")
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
        steps.add("${a1}x + ${b1}y = $c1")
        steps.add("${a2}x + ${b2}y = $c2")
        steps.add("Используем метод Крамера")

        if (determinant == 0) {
            steps.add("Главный определитель равен 0")
            steps.add("Система не имеет единственного решения")
            return steps.joinToString("\n")
        }

        val determinantX = c1 * b2 - c2 * b1
        val determinantY = a1 * c2 - a2 * c1

        val x = determinantX.toDouble() / determinant
        val y = determinantY.toDouble() / determinant

        steps.add("D = $a1 × ${b2} - $a2 × $b1 = $determinant")
        steps.add("Dx = $c1 × ${b2} - $c2 × $b1 = $determinantX")
        steps.add("Dy = $a1 × $c2 - $a2 × $c1 = $determinantY")
        steps.add("x = Dx / D = ${format(x)}")
        steps.add("y = Dy / D = ${format(y)}")
        steps.add("Ответ: x = ${format(x)}, y = ${format(y)}")

        return steps.joinToString("\n")
    }

    fun formulaSteps(type: String, a: Int, b: Int): String {
        val steps = mutableListOf<String>()

        when (type) {
            "square_sum" -> {
                val result = a * a + 2 * a * b + b * b
                steps.add("Формула: (a + b)² = a² + 2ab + b²")
                steps.add("Подставляем a = $a, b = $b")
                steps.add("($a + $b)² = $a² + 2 × $a × $b + $b²")
                steps.add("= ${a * a} + ${2 * a * b} + ${b * b}")
                steps.add("= $result")
            }
            "square_difference" -> {
                val result = a * a - 2 * a * b + b * b
                steps.add("Формула: (a - b)² = a² - 2ab + b²")
                steps.add("Подставляем a = $a, b = $b")
                steps.add("($a - $b)² = $a² - 2 × $a × $b + $b²")
                steps.add("= ${a * a} - ${2 * a * b} + ${b * b}")
                steps.add("= $result")
            }
            "difference_of_squares" -> {
                val result = (a + b) * (a - b)
                steps.add("Формула: (a + b)(a - b) = a² - b²")
                steps.add("Подставляем a = $a, b = $b")
                steps.add("($a + $b)($a - $b) = $a² - $b²")
                steps.add("= ${a * a} - ${b * b}")
                steps.add("= $result")
            }
            "cube_sum" -> {
                val result = a * a * a + 3 * a * a * b + 3 * a * b * b + b * b * b
                steps.add("Формула: (a + b)³ = a³ + 3a²b + 3ab² + b³")
                steps.add("Подставляем a = $a, b = $b")
                steps.add("= $result")
            }
            "cube_difference" -> {
                val result = a * a * a - 3 * a * a * b + 3 * a * b * b - b * b * b
                steps.add("Формула: (a - b)³ = a³ - 3a²b + 3ab² - b³")
                steps.add("Подставляем a = $a, b = $b")
                steps.add("= $result")
            }
            else -> {
                steps.add("Неизвестная формула")
            }
        }

        return steps.joinToString("\n")
    }

    private fun format(value: Double): String {
        return if (value == value.toLong().toDouble()) {
            value.toLong().toString()
        } else {
            String.format("%.3f", value)
        }
    }
}

data class Fraction(val numerator: Int, val denominator: Int) {
    init {
        require(denominator != 0) { "Знаменатель не может быть 0" }
    }

    fun reduce(): Fraction {
        val gcdValue = gcd(abs(numerator), abs(denominator))
        var newNumerator = numerator / gcdValue
        var newDenominator = denominator / gcdValue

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
            "${reduced.numerator}/${reduced.denominator}"
        }
    }
}
