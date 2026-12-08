package com.example.watchmath.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.Text
import com.example.watchmath.MathEngine
import com.example.watchmath.Step

@Composable
fun CalculatorScreen() {
    var screen by remember { mutableStateOf("menu") }
    var steps by remember { mutableStateOf(listOf<Step>()) }

    var fractionInput by remember { mutableStateOf("2/3 + 1/6") }
    var linearInput by remember { mutableStateOf("2x+4=10") }
    var quadraticInput by remember { mutableStateOf("1 -5 6") }
    var squareInput by remember { mutableStateOf("7") }
    var aInput by remember { mutableStateOf("3") }
    var bInput by remember { mutableStateOf("2") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        when (screen) {

            "menu" -> MenuScreen { screen = it }

            "fraction" -> FractionScreen(
                value = fractionInput,
                onValueChange = { fractionInput = it },
                onSolve = {
                    steps = MathEngine.fraction(fractionInput)
                    screen = "result"
                },
                onBack = { screen = "menu" }
            )

            "linear" -> LinearScreen(
                value = linearInput,
                onValueChange = { linearInput = it },
                onSolve = {
                    steps = MathEngine.linearEquation(linearInput)
                    screen = "result"
                },
                onBack = { screen = "menu" }
            )

            "quadratic" -> QuadraticScreen(
                value = quadraticInput,
                onValueChange = { quadraticInput = it },
                onSolve = {
                    steps = MathEngine.quadraticEquation(quadraticInput)
                    screen = "result"
                },
                onBack = { screen = "menu" }
            )

            "square" -> SquareScreen(
                value = squareInput,
                onValueChange = { squareInput = it },
                onSolve = {
                    steps = MathEngine.square(squareInput)
                    screen = "result"
                },
                onBack = { screen = "menu" }
            )

            "short" -> ShortMultiplicationScreen(
                a = aInput,
                b = bInput,
                onAChange = { aInput = it },
                onBChange = { bInput = it },
                onFormula = { type ->
                    val a = aInput.toDoubleOrNull() ?: 0.0
                    val b = bInput.toDoubleOrNull() ?: 0.0

                    steps = MathEngine.shortMultiplication(a, b, type)
                    screen = "result"
                },
                onBack = { screen = "menu" }
            )

            else -> ResultScreen(
                steps = steps,
                onBack = { screen = "menu" }
            )
        }
    }
}

@Composable
private fun MenuScreen(onSelect: (String) -> Unit) {
    Title("WatchMath")

    WearButton("Дроби") { onSelect("fraction") }
    SpacerSmall()

    WearButton("Уравнения") { onSelect("linear") }
    SpacerSmall()

    WearButton("Квадратное уравнение") { onSelect("quadratic") }
    SpacerSmall()

    WearButton("Квадрат") { onSelect("square") }
    SpacerSmall()

    WearButton("Сокр. умножение") { onSelect("short") }
}

@Composable
private fun FractionScreen(
    value: String,
    onValueChange: (String) -> Unit,
    onSolve: () -> Unit,
    onBack: () -> Unit
) {
    Title("Дроби")

    InputField(
        value = value,
        onValueChange = onValueChange,
        label = "2/3 + 1/6"
    )

    SpacerSmall()

    WearButton("Решить") { onSolve() }
    SpacerSmall()

    WearButton("Назад") { onBack() }
}

@Composable
private fun LinearScreen(
    value: String,
    onValueChange: (String) -> Unit,
    onSolve: () -> Unit,
    onBack: () -> Unit
) {
    Title("Линейное")

    InputField(
        value = value,
        onValueChange = onValueChange,
        label = "2x+4=10"
    )

    SpacerSmall()

    WearButton("Решить") { onSolve() }
    SpacerSmall()

    WearButton("Назад") { onBack() }
}

@Composable
private fun QuadraticScreen(
    value: String,
    onValueChange: (String) -> Unit,
    onValueChange2: (String) -> Unit = {},
    onSolve: () -> Unit,
    onBack: () -> Unit
) {
    Title("Квадратное")

    InputField(
        value = value,
        onValueChange = onValueChange,
        label = "1 -5 6"
    )

    SpacerSmall()

    WearButton("Решить") { onSolve() }
    SpacerSmall()

    WearButton("Назад") { onBack() }
}

@Composable
private fun SquareScreen(
    value: String,
    onValueChange: (String) -> Unit,
    onSolve: () -> Unit,
    onBack: () -> Unit
) {
    Title("Квадрат")

    InputField(
        value = value,
        onValueChange = onValueChange,
        label = "7"
    )

    SpacerSmall()

    WearButton("Возвести в квадрат") { onSolve() }
    SpacerSmall()

    WearButton("Назад") { onBack() }
}

@Composable
private fun ShortMultiplicationScreen(
    a: String,
    b: String,
    onAChange: (String) -> Unit,
    onBChange: (String) -> Unit,
    onFormula: (String) -> Unit,
    onBack: () -> Unit
) {
    Title("Формулы")

    InputField(
        value = a,
        onValueChange = onAChange,
        label = "a"
    )

    SpacerSmall()

    InputField(
        value = b,
        onValueChange = onBChange,
        label = "b"
    )

    SpacerSmall()

    WearButton("(a + b)²") { onFormula("sum_sq") }
    SpacerSmall()

    WearButton("(a - b)²") { onFormula("diff_sq") }
    SpacerSmall()

    WearButton("(a+b)(a-b)") { onFormula("difference_squares") }
    SpacerSmall()

    WearButton("(a + b)³") { onFormula("sum_cube") }
    SpacerSmall()

    WearButton("Назад") { onBack() }
}

@Composable
private fun ResultScreen(
    steps: List<Step>,
    onBack: () -> Unit
) {
    Title("Решение")

    if (steps.isEmpty()) {
        Text("Нет данных")
    }

    steps.forEach { step ->
        Text(
            text = step.title,
            color = Color(0xFF7CDBFF),
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = step.detail,
            fontSize = 14.sp,
            lineHeight = 18.sp
        )

        Spacer(Modifier.height(10.dp))
    }

    SpacerSmall()

    WearButton("Назад") { onBack() }
}

@Composable
private fun Title(text: String) {
    Text(
        text = text,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = Color.White
    )

    Spacer(Modifier.height(12.dp))
}

@Composable
private fun InputField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String
) {
    androidx.wear.compose.material.OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(label) }
    )
}

@Composable
private fun WearButton(
    text: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(text)
    }
}

@Composable
private fun SpacerSmall() {
    Spacer(Modifier.height(8.dp))
}
