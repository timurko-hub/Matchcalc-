package com.example.watchmath

object MathEngine {
    fun calculate(expression: String): String {
        return try {
            val engine = javax.script.ScriptEngineManager()
                .getEngineByName("JavaScript")
            val result = engine?.eval(expression)
            result?.toString() ?: "Ошибка"
        } catch (e: Exception) {
            "Ошибка"
        }
    }
}
