package com.example.watchmath

object MathEngine {

    fun calculate(expression: String): String {
        return try {
            val clean = expression.replace("×", "*").replace("÷", "/")
            val result = evaluateSimple(clean)
            formatNumber(result)
        } catch (e: Exception) {
            "Ошибка"
        }
    }

    private fun evaluateSimple(expression: String): Double {
        val tokens = tokenize(expression)
        val values = mutableListOf<Double>()
        val operators = mutableListOf<Char>()

        var index = 0

        while (index < tokens.size) {
            val token = tokens[index]

            when {
                token[0] == '(' -> {
                    operators.add('(')
                }

                token[0] == ')' -> {
                    while (operators.isNotEmpty() && operators.last() != '(') {
                        applyOperator(values, operators)
                    }
                    if (operators.isNotEmpty()) operators.removeLast()
                }

                token[0] == '+' || token[0] == '-' ||
                token[0] == '*' || token[0] == '/' -> {
                    while (
                        operators.isNotEmpty() &&
                        operators.last() != '(' &&
                        priority(operators.last()) >= priority(token[0])
                    ) {
                        applyOperator(values, operators)
                    }
                    operators.add(token[0])
                }

                else -> {
                    values.add(token.toDouble())
                }
            }

            index++
        }

        while (operators.isNotEmpty()) {
            applyOperator(values, operators)
        }

        return values.last()
    }

    private fun tokenize(expression: String): List<String> {
        val tokens = mutableListOf<String>()
        var number = ""

        for (char in expression) {
            when {
                char.isDigit() || char == '.' -> number += char

                char == '(' || char == ')' ||
                char == '+' || char == '-' ||
                char == '*' || char == '/' -> {
                    if (number.isNotEmpty()) {
                        tokens.add(number)
                        number = ""
                    }
                    tokens.add(char.toString())
                }
            }
        }

        if (number.isNotEmpty()) {
            tokens.add(number)
        }

        return tokens
    }

    private fun priority(operator: Char): Int {
        return when (operator) {
            '*', '/' -> 2
            '+', '-' -> 1
            else -> 0
        }
    }

    private fun applyOperator(
        values: MutableList<Double>,
        operators: MutableList<Char>
    ) {
        if (values.size < 2 || operators.isEmpty()) return

        val right = values.removeLast()
        val left = values.removeLast()
        val operator = operators.removeLast()

        val result = when (operator) {
            '+' -> left + right
            '-' -> left - right
            '*' -> left * right
            '/' -> if (right != 0.0) left / right else throw ArithmeticException()
            else -> throw IllegalArgumentException()
        }

        values.add(result)
    }

    private fun formatNumber(value: Double): String {
        return if (value == value.toLong().toDouble()) {
            value.toLong().toString()
        } else {
            value.toString()
        }
    }
}
