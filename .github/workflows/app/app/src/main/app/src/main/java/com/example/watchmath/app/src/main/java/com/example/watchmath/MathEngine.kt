package com.example.watchmath

import kotlin.math.sqrt

data class Step(
    val title: String,
    val detail: String
)

object MathEngine {

    private fun gcd(a: Int, b: Int): Int =
        if (b == 0) a else gcd(b, a % b)

    private fun abs(value: Int): Int =
        if (value < 0) -value else value

    fun fraction(expression: String): List<Step> {
        return try {
            val clean = expression.replace(" ", "")
            val regex = Regex("""^(-?d+)/(-?d+)([+-*/])(-?d+)/(-?d+)$""")

            val match = regex.find(clean)
                ?: return listOf(
                    Step("Ошибка формата", "Введите так: 2/3 + 1/6")
                )

            val (a, b, op, c, d) = match.destructured

            val n1 = a.toInt()
            val d1 = b.toInt()
            val n2 = c.toInt()
            val d2 = d.toInt()

            if (d1 == 0 || d2 == 0) {
                return listOf(Step("Ошибка", "Знаменатель не может быть 0."))
            }

            val steps = mutableListOf<Step>()
            steps += Step("Исходное выражение", "$n1/$d1 $op $n2/$d2")

            var numerator = 0
            var denominator = 0

            when (op) {
                "+" -> {
                    numerator = n1 * d2 + n2 * d1
                    denominator = d1 * d2

                    steps += Step("Общий знаменатель", "$d1 × $d2 = $denominator")
                    steps += Step("Числитель", "${n1 * d2} + ${n2 * d1} = $numerator")
                }

                "-" -> {
                    numerator = n1 * d2 - n2 * d1
                    denominator = d1 * d2

                    steps += Step("Общий знаменатель", "$d1 × $d2 = $denominator")
                    steps += Step("Числитель", "${n1 * d2} - ${n2 * d1} = $numerator")
                }

                "*" -> {
                    numerator = n1 * n2
                    denominator = d1 * d2

                    steps += Step("Умножение", "($n1 × $n2)/($d1 × $d2)")
                }

                "/" -> {
                    if (n2 == 0) {
                        return steps + Step("Ошибка", "Деление на ноль.")
                    }

                    numerator = n1 * d2
                    denominator = d1 * n2

                    steps += Step("Деление", "Умножаем на обратную дробь:")
                    steps += Step("Преобразование", "$n1/$d1 × $d2/$n2")
                }
            }

            val g = gcd(abs(numerator), abs(denominator))

            var resultNum = numerator / g
            var resultDen = denominator / g

            if (resultDen < 0) {
                resultNum = -resultNum
                resultDen = -resultDen
            }

            steps += Step("Сокращение", "НОД($numerator, $denominator) = $g")
            steps += Step("Ответ", "$resultNum/$resultDen")

            if (resultDen == 1) {
                steps += Step("Как целое число", "$resultNum")
            }

            steps

        } catch (e: Exception) {
            listOf(
                Step("Ошибка", "Не удалось разобрать выражение."),
                Step("Пример", "2/3 + 1/6")
            )
        }
    }

    fun linearEquation(input: String): List<Step> {
        return try {
            val clean = input.replace(" ", "").lowercase()

            val regex = Regex("""^(-?d*.?d*)x([+-]d*.?d+)=(-?d*.?d+)$""")
            val match = regex.find(clean)
                ?: return listOf(
                    Step("Ошибка формата", "Введите так: 2x+4=10")
                )

            val aText = match.groupValues[1]
            val bText = match.groupValues[2]
            val cText = match.groupValues[3]

            val a = if (aText == "" || aText == "+") 1.0
            else if (aText == "-") -1.0
            else aText.toDouble()

            val b = bText.toDouble()
            val c = cText.toDouble()

            val steps = mutableListOf<Step>()
            steps += Step("Уравнение", "$a x + $b = $c")

            if (a == 0.0) {
                return if (b == c) {
                    listOf(
                        Step("Особый случай", "x может быть любым числом."),
                        Step("Ответ", "x ∈ ℝ")
                    )
                } else {
                    listOf(Step("Ответ", "Уравнение не имеет решений."))
                }
            }

            steps += Step("Переносим число", "$a x = ${c - b}")
            steps += Step("Делим на коэффициент", "x = ${c - b} / $a")

            val x = (c - b) / a

            steps += Step("Ответ", "x = $x")
            steps

        } catch (e: Exception) {
            listOf(
                Step("Ошибка", "Не удалось разобрать уравнение."),
                Step("Пример", "2x+4=10")
            )
        }
    }

    fun quadraticEquation(input: String): List<Step> {
        return try {
            val parts = input.split(" ", ",").filter { it.isNotBlank() }

            if (parts.size != 3) {
                return listOf(
                    Step("Ошибка формата", "Введите три числа через пробел."),
                    Step("Пример", "1 -5 6"),
                    Step("Расшифровка", "x² - 5x + 6 = 0")
                )
            }

            val a = parts[0].toDouble()
            val b = parts[1].toDouble()
            val c = parts[2].toDouble()

            val steps = mutableListOf<Step>()
            steps += Step("Уравнение", "$a x² + $b x + $c = 0")

            if (a == 0.0) {
                return linearEquation("${b}x+$c=0")
            }

            val d = b * b - 4 * a * c

            steps += Step("Дискриминант", "D = b² - 4ac")
            steps += Step("Подстановка", "D = ${b * b} - 4 × $a × $c")
            steps += Step("Значение D", "D = $d")

            when {
                d > 0 -> {
                    val x1 = (-b + sqrt(d)) / (2 * a)
                    val x2 = (-b - sqrt(d)) / (2 * a)

                    steps += Step("Формула корней", "x = (-b ± √D) / 2a")
                    steps += Step("Первый корень", "x₁ = $x1")
                    steps += Step("Второй корень", "x₂ = $x2")
                }

                d == 0.0 -> {
                    val x = -b / (2 * a)

                    steps += Step("Один корень", "x = -b / 2a")
                    steps += Step("Ответ", "x = $x")
                }

                else -> {
                    steps += Step("Нет корней", "D < 0")
                    steps += Step("Ответ", "Действительных корней нет.")
                }
            }

            steps

        } catch (e: Exception) {
            listOf(
                Step("Ошибка", "Введите коэффициенты через пробел."),
                Step("Пример", "1 -5 6")
            )
        }
    }

    fun shortMultiplication(a: Double, b: Double, type: String): List<Step> {
        return when (type) {
            "sum_sq" -> listOf(
                Step("Формула", "(a + b)² = a² + 2ab + b²"),
                Step("Подстановка", "($a + $b)²"),
                Step("Первый квадрат", "a² = ${a * a}"),
                Step("Удвоенное произведение", "2ab = ${2 * a * b}"),
                Step("Второй квадрат", "b² = ${b * b}"),
                Step("Ответ", "${a * a} + ${2 * a * b} + ${b * b}")
            )

            "diff_sq" -> listOf(
                Step("Формула", "(a - b)² = a² - 2ab + b²"),
                Step("Подстановка", "($a - $b)²"),
                Step("Первый квадрат", "a² = ${a * a}"),
                Step("Удвоенное произведение", "2ab = ${2 * a * b}"),
                Step("Второй квадрат", "b² = ${b * b}"),
                Step("Ответ", "${a * a} - ${2 * a * b} + ${b * b}")
            )

            "difference_squares" -> listOf(
                Step("Формула", "(a + b)(a - b) = a² - b²"),
                Step("Подстановка", "($a + $b)($a - $b)"),
                Step("Квадрат первого", "a² = ${a * a}"),
                Step("Квадрат второго", "b² = ${b * b}"),
                Step("Ответ", "${a * a} - ${b * b}")
            )

            "sum_cube" -> listOf(
                Step("Формула", "(a + b)³ = a³ + 3a²b + 3ab² + b³"),
                Step("Подстановка", "($a + $b)³"),
                Step("Первый член", "a³ = ${a * a * a}"),
                Step("Второй член", "3a²b = ${3 * a * a * b}"),
                Step("Третий член", "3ab² = ${3 * a * b * b}"),
                Step("Четвёртый член", "b³ = ${b * b * b}"),
                Step(
                    "Ответ",
                    "${a * a * a} + ${3 * a * a * b} + ${3 * a * b * b} + ${b * b * b}"
                )
            )

            else -> listOf(Step("Ошибка", "Выберите формулу."))
        }
    }

    fun square(input: String): List<Step> {
        return try {
            val value = input.replace(" ", "").toDouble()
            val result = value * value

            listOf(
                Step("Исходное число", "a = $value"),
                Step("Формула", "a² = a × a"),
                Step("Вычисление", "$value × $value"),
                Step("Ответ", "$result")
            )

        } catch (e: Exception) {
            listOf(
                Step("Ошибка", "Введите одно число."),
                Step("Пример", "7")
            )
        }
    }
}
