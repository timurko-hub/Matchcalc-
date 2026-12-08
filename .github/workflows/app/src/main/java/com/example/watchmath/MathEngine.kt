package com.example.watchmath

import kotlin.math.sqrt

data class Fraction(val numerator: Int, val denominator: Int) {
    init {
        require(denominator != 0) { "Знаменатель не может быть 0" }
    }

    fun reduce(): Fraction {
        var a = numerator
        var b = denominator
        while (b != 0) {
            val temp = b
            b = a % b
            a = temp
        }
        val gcd = if (a == 0) 1 else kotlin.math.abs(a)
        var num = numerator / gcd
        var den = denominator / gcd

        if (den < 0) {
            num = -num
            den = -den
        }

        return Fraction(num, den)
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

object MathEngine {

    fun solveLinear(a: Double, b: Double): String {
        return when {
            a == 0.0 && b == 0.0 -> "Бесконечно много решений"
            a == 0.0 -> "Нет решений"
            else -> {
                val x = -b / a
                "x = ${format(x)}"
            }
        }
    }

    fun solveQuadratic(a: Double, b: Double, c: Double): String {
        if (a == 0.0) {
            return solveLinear(b, c)
        }

        val discriminant = b * b - 4 * a * c

        return when {
            discriminant > 0 -> {
                val x1 = (-b + sqrt(discriminant)) / (2 * a)
                val x2 = (-b - sqrt(discriminant)) / (2 * a)
                "D = ${format(discriminant)}\nx₁ = ${format(x1)}\nx₂ = ${format(x2)}"
            }
            discriminant == 0.0 -> {
                val x = -b / (2 * a)
                "D = 0\nx = ${format(x)}"
            }
            else -> "Действительных корней нет\nD = ${format(discriminant)}"
        }
    }

    fun expandFormula(type: String, a: Double, b: Double): String {
        return when (type) {
            "square_sum" -> {
                val result = a * a + 2 * a * b + b * b
                "(a + b)² = a² + 2ab + b²\n= ${format(result)}"
            }
            "square_difference" -> {
                val result = a * a - 2 * a * b + b * b
                "(a - b)² = a² - 2ab + b²\n= ${format(result)}"
            }
            "difference_of_squares" -> {
                val result = (a + b) * (a - b)
                "(a + b)(a - b) = a² - b²\n= ${format(result)}"
            }
            "cube_sum" -> {
                val result = a * a * a + 3 * a * a * b + 3 * a * b * b + b * b * b
                "(a + b)³ = a³ + 3a²b + 3ab² + b³\n= ${format(result)}"
            }
            "cube_difference" -> {
                val result = a * a * a - 3 * a * a * b + 3 * a * b * b - b * b * b
                "(a - b)³ = a³ - 3a²b + 3ab² - b³\n= ${format(result)}"
            }
            else -> "Неизвестная формула"
        }
    }

    fun addFractions(a: Fraction, b: Fraction): Fraction {
        val numerator = a.numerator * b.denominator + b.numerator * a.denominator
        val denominator = a.denominator * b.denominator
        return Fraction(numerator, denominator).reduce()
    }

    fun subtractFractions(a: Fraction, b: Fraction): Fraction {
        val numerator = a.numerator * b.denominator - b.numerator * a.denominator
        val denominator = a.denominator * b.denominator
        return Fraction(numerator, denominator).reduce()
    }

    fun multiplyFractions(a: Fraction, b: Fraction): Fraction {
        return Fraction(
            a.numerator * b.numerator,
            a.denominator * b.denominator
        ).reduce()
    }

    fun divideFractions(a: Fraction, b: Fraction): Fraction {
        require(b.numerator != 0) { "Нельзя делить на 0" }
        return Fraction(
            a.numerator * b.denominator,
            a.denominator * b.numerator
        ).reduce()
    }

    private fun format(value: Double): String {
        return if (value == value.toLong().toDouble()) {
            value.toLong().toString()
        } else {
            String.format("%.3f", value)
        }
    }
}
