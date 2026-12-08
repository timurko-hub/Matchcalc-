package com.example.watchmath

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                WatchMathApp()
            }
        }
    }
}

@Composable
fun WatchMathApp() {
    var screen by remember { mutableStateOf("menu") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(14.dp),
        contentAlignment = Alignment.Center
    ) {
        when (screen) {
            "menu" -> MenuScreen(
                onFractions = { screen = "fractions" },
                onRational = { screen = "rational" },
                onLinear = { screen = "linear" },
                onQuadratic = { screen = "quadratic" },
                onSystem = { screen = "system" },
                onFormulas = { screen = "formulas" }
            )
            "fractions" -> FractionsScreen { screen = "menu" }
            "rational" -> RationalScreen { screen = "menu" }
            "linear" -> LinearScreen { screen = "menu" }
            "quadratic" -> QuadraticScreen { screen = "menu" }
            "system" -> SystemScreen { screen = "menu" }
            "formulas" -> FormulasScreen { screen = "menu" }
        }
    }
}

@Composable
fun MenuScreen(
    onFractions: () -> Unit,
    onRational: () -> Unit,
    onLinear: () -> Unit,
    onQuadratic: () -> Unit,
    onSystem: () -> Unit,
    onFormulas: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "WatchMath",
            fontSize = 18.sp,
            color = Color.White,
            textAlign = TextAlign.Center
        )

        SpacerSmall()

        RoundButton("Дроби", onFractions)
        RoundButton("Дроби с x", onRational)
        RoundButton("Уравнение", onLinear)
        RoundButton("Квадратное", onQuadratic)
        RoundButton("Система", onSystem)
        RoundButton("Формулы", onFormulas)
    }
}

@Composable
fun FractionsScreen(onBack: () -> Unit) {
    var numerator1 by remember { mutableStateOf("1") }
    var denominator1 by remember { mutableStateOf("2") }
    var numerator2 by remember { mutableStateOf("1") }
    var denominator2 by remember { mutableStateOf("3") }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Дроби", fontSize = 16.sp, color = Color.White)

        SpacerSmall()

        Row {
            SmallField(numerator1) { numerator1 = it }
            SmallField(denominator1) { denominator1 = it }
        }

        Row {
            SmallField(numerator2) { numerator2 = it }
            SmallField(denominator2) { denominator2 = it }
        }

        SpacerSmall()

        Row {
            RoundButton("+") {
                result = safe {
                    MathEngine.fractionSteps(
                        numerator1.toInt(),
                        denominator1.toInt(),
                        numerator2.toInt(),
                        denominator2.toInt(),
                        "+"
                    )
                }
            }

            RoundButton("-") {
                result = safe {
                    MathEngine.fractionSteps(
                        numerator1.toInt(),
                        denominator1.toInt(),
                        numerator2.toInt(),
                        denominator2.toInt(),
                        "-"
                    )
                }
            }
        }

        Row {
            RoundButton("×") {
                result = safe {
                    MathEngine.fractionSteps(
                        numerator1.toInt(),
                        denominator1.toInt(),
                        numerator2.toInt(),
                        denominator2.toInt(),
                        "×"
                    )
                }
            }

            RoundButton("÷") {
                result = safe {
                    MathEngine.fractionSteps(
                        numerator1.toInt(),
                        denominator1.toInt(),
                        numerator2.toInt(),
                        denominator2.toInt(),
                        "÷"
                    )
                }
            }
        }

        SpacerSmall()

        StepText(result)

        SpacerSmall()

        RoundButton("Назад", onBack)
    }
}

@Composable
fun RationalScreen(onBack: () -> Unit) {
    var a by remember { mutableStateOf("1") }
    var b by remember { mutableStateOf("2") }
    var c by remember { mutableStateOf("3") }
    var d by remember { mutableStateOf("1") }
    var e by remember { mutableStateOf("1") }
    var f by remember { mutableStateOf("4") }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Дроби с x", fontSize = 16.sp, color = Color.White)

        SpacerSmall()

        Row {
            SmallField(a) { a = it }
            SmallField(b) { b = it }
            SmallField(c) { c = it }
        }

        Row {
            SmallField(d) { d = it }
            SmallField(e) { e = it }
            SmallField(f) { f = it }
        }

        SpacerSmall()

        Row {
            RoundButton("+") {
                result = safe {
                    MathEngine.rationalXSteps(
                        a.toInt(), b.toInt(), c.toInt(),
                        d.toInt(), e.toInt(), f.toInt(),
                        "+"
                    )
                }
            }

            RoundButton("-") {
                result = safe {
                    MathEngine.rationalXSteps(
                        a.toInt(), b.toInt(), c.toInt(),
                        d.toInt(), e.toInt(), f.toInt(),
                        "-"
                    )
                }
            }
        }

        SpacerSmall()

        StepText(result)

        SpacerSmall()

        RoundButton("Назад", onBack)
    }
}

@Composable
fun LinearScreen(onBack: () -> Unit) {
    var a by remember { mutableStateOf("2") }
    var b by remember { mutableStateOf("3") }
    var c by remember { mutableStateOf("1") }
    var d by remember { mutableStateOf("7") }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("ax + b = cx + d", fontSize = 14.sp, color = Color.White)

        SpacerSmall()

        Row {
            SmallField(a) { a = it }
            SmallField(b) { b = it }
        }

        Row {
            SmallField(c) { c = it }
            SmallField(d) { d = it }
        }

        SpacerSmall()

        RoundButton("Решить") {
            result = safe {
                MathEngine.linearSteps(
                    a.toInt(),
                    b.toInt(),
                    c.toInt(),
                    d.toInt()
                )
            }
        }

        SpacerSmall()

        StepText(result)

        SpacerSmall()

        RoundButton("Назад", onBack)
    }
}

@Composable
fun QuadraticScreen(onBack: () -> Unit) {
    var a by remember { mutableStateOf("1") }
    var b by remember { mutableStateOf("-3") }
    var c by remember { mutableStateOf("2") }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("ax² + bx + c = 0", fontSize = 14.sp, color = Color.White)

        SpacerSmall()

        Row {
            SmallField(a) { a = it }
            SmallField(b) { b = it }
        }

        SmallField(c) { c = it }

        SpacerSmall()

        RoundButton("Решить") {
            result = safe {
                MathEngine.quadraticSteps(
                    a.toInt(),
                    b.toInt(),
                    c.toInt()
                )
            }
        }

        SpacerSmall()

        StepText(result)

        SpacerSmall()

        RoundButton("Назад", onBack)
    }
}

@Composable
fun SystemScreen(onBack: () -> Unit) {
    var a1 by remember { mutableStateOf("2") }
    var b1 by remember { mutableStateOf("3") }
    var c1 by remember { mutableStateOf("8") }
    var a2 by remember { mutableStateOf("1") }
    var b2 by remember { mutableStateOf("-1") }
    var c2 by remember { mutableStateOf("1") }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Система", fontSize = 16.sp, color = Color.White)

        SpacerSmall()

        Row {
            SmallField(a1) { a1 = it }
            SmallField(b1) { b1 = it }
            SmallField(c1) { c1 = it }
        }

        Row {
            SmallField(a2) { a2 = it }
            SmallField(b2) { b2 = it }
            SmallField(c2) { c2 = it }
        }

        SpacerSmall()

        RoundButton("Решить") {
            result = safe {
                MathEngine.systemSteps(
                    a1.toInt(), b1.toInt(), c1.toInt(),
                    a2.toInt(), b2.toInt(), c2.toInt()
                )
            }
        }

        SpacerSmall()

        StepText(result)

        SpacerSmall()

        RoundButton("Назад", onBack)
    }
}

@Composable
fun FormulasScreen(onBack: () -> Unit) {
    var a by remember { mutableStateOf("2") }
    var b by remember { mutableStateOf("3") }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Формулы", fontSize = 16.sp, color = Color.White)

        SpacerSmall()

        Row {
            SmallField(a) { a = it }
            SmallField(b) { b = it }
        }

        SpacerSmall()

        RoundButton("(a+b)²") {
            result = MathEngine.formulaSteps("square_sum", a.toInt(), b.toInt())
        }

        RoundButton("(a-b)²") {
            result = MathEngine.formulaSteps("square_difference", a.toInt(), b.toInt())
        }

        RoundButton("a²-b²") {
            result = MathEngine.formulaSteps("difference_of_squares", a.toInt(), b.toInt())
        }

        RoundButton("(a+b)³") {
            result = MathEngine.formulaSteps("cube_sum", a.toInt(), b.toInt())
        }

        RoundButton("(a-b)³") {
            result = MathEngine.formulaSteps("cube_difference", a.toInt(), b.toInt())
        }

        SpacerSmall()

        StepText(result)

        SpacerSmall()

        RoundButton("Назад", onBack)
    }
}

@Composable
fun RoundButton(
    text: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .padding(3.dp)
            .size(width = 82.dp, height = 38.dp)
    ) {
        Text(
            text = text,
            fontSize = 11.sp,
            maxLines = 1
        )
    }
}

@Composable
fun SmallField(
    value: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier
            .padding(2.dp)
            .size(width = 58.dp, height = 48.dp),
        textStyle = androidx.compose.ui.text.TextStyle(
            fontSize = 12.sp,
            color = Color.White
        ),
        singleLine = true
    )
}

@Composable
fun StepText(text: String) {
    Text(
        text = text,
        fontSize = 11.sp,
        color = Color.White,
        textAlign = TextAlign.Center,
        modifier = Modifier.padding(4.dp)
    )
}

@Composable
fun SpacerSmall() {
    Box(modifier = Modifier.size(height = 6.dp, width = 1.dp))
}

private inline fun safe(block: () -> String): String {
    return try {
        block()
    } catch (e: Exception) {
        "Ошибка: ${e.message}"
    }
}
