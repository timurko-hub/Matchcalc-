package com.example.watchmath

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
            .padding(18.dp),
        contentAlignment = Alignment.Center
    ) {
        when (screen) {
            "menu" -> MenuScreen(
                onFractions = { screen = "fractions" },
                onLinear = { screen = "linear" },
                onQuadratic = { screen = "quadratic" },
                onFormulas = { screen = "formulas" }
            )
            "fractions" -> FractionsScreen { screen = "menu" }
            "linear" -> LinearScreen { screen = "menu" }
            "quadratic" -> QuadraticScreen { screen = "menu" }
            "formulas" -> FormulasScreen { screen = "menu" }
        }
    }
}

@Composable
fun MenuScreen(
    onFractions: () -> Unit,
    onLinear: () -> Unit,
    onQuadratic: () -> Unit,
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
            fontSize = 20.sp,
            color = Color.White,
            textAlign = TextAlign.Center
        )

        SpacerSmall()

        RoundButton("Дроби", onFractions)
        RoundButton("Линейное", onLinear)
        RoundButton("Квадратное", onQuadratic)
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
        Text("Дроби", fontSize = 18.sp, color = Color.White)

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
                result = try {
                    MathEngine.addFractions(
                        Fraction(numerator1.toInt(), denominator1.toInt()),
                        Fraction(numerator2.toInt(), denominator2.toInt())
                    ).toString()
                } catch (e: Exception) {
                    "Ошибка"
                }
            }

            RoundButton("-") {
                result = try {
                    MathEngine.subtractFractions(
                        Fraction(numerator1.toInt(), denominator1.toInt()),
                        Fraction(numerator2.toInt(), denominator2.toInt())
                    ).toString()
                } catch (e: Exception) {
                    "Ошибка"
                }
            }
        }

        Row {
            RoundButton("×") {
                result = try {
                    MathEngine.multiplyFractions(
                        Fraction(numerator1.toInt(), denominator1.toInt()),
                        Fraction(numerator2.toInt(), denominator2.toInt())
                    ).toString()
                } catch (e: Exception) {
                    "Ошибка"
                }
            }

            RoundButton("÷") {
                result = try {
                    MathEngine.divideFractions(
                        Fraction(numerator1.toInt(), denominator1.toInt()),
                        Fraction(numerator2.toInt(), denominator2.toInt())
                    ).toString()
                } catch (e: Exception) {
                    "Ошибка"
                }
            }
        }

        SpacerSmall()

        Text(
            text = result,
            fontSize = 16.sp,
            color = Color.White,
            textAlign = TextAlign.Center
        )

        SpacerSmall()

        RoundButton("Назад", onBack)
    }
}

@Composable
fun LinearScreen(onBack: () -> Unit) {
    var a by remember { mutableStateOf("2") }
    var b by remember { mutableStateOf("-4") }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("ax + b = 0", fontSize = 16.sp, color = Color.White)

        SpacerSmall()

        SmallField(a) { a = it }
        SmallField(b) { b = it }

        SpacerSmall()

        RoundButton("Решить") {
            result = try {
                MathEngine.solveLinear(a.toDouble(), b.toDouble())
            } catch (e: Exception) {
                "Ошибка"
            }
        }

        SpacerSmall()

        Text(
            text = result,
            fontSize = 14.sp,
            color = Color.White,
            textAlign = TextAlign.Center
        )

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
        Text("ax² + bx + c = 0", fontSize = 15.sp, color = Color.White)

        SpacerSmall()

        Row {
            SmallField(a) { a = it }
            SmallField(b) { b = it }
        }

        SmallField(c) { c = it }

        SpacerSmall()

        RoundButton("Решить") {
            result = try {
                MathEngine.solveQuadratic(
                    a.toDouble(),
                    b.toDouble(),
                    c.toDouble()
                )
            } catch (e: Exception) {
                "Ошибка"
            }
        }

        SpacerSmall()

        Text(
            text = result,
            fontSize = 13.sp,
            color = Color.White,
            textAlign = TextAlign.Center
        )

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
        Text("Формулы", fontSize = 18.sp, color = Color.White)

        SpacerSmall()

        Row {
            SmallField(a) { a = it }
            SmallField(b) { b = it }
        }

        SpacerSmall()

        RoundButton("(a+b)²") {
            result = MathEngine.expandFormula(
                "square_sum",
                a.toDouble(),
                b.toDouble()
            )
        }

        RoundButton("(a-b)²") {
            result = MathEngine.expandFormula(
                "square_difference",
                a.toDouble(),
                b.toDouble()
            )
        }

        RoundButton("a²-b²") {
            result = MathEngine.expandFormula(
                "difference_of_squares",
                a.toDouble(),
                b.toDouble()
            )
        }

        RoundButton("(a+b)³") {
            result = MathEngine.expandFormula(
                "cube_sum",
                a.toDouble(),
                b.toDouble()
            )
        }

        RoundButton("(a-b)³") {
            result = MathEngine.expandFormula(
                "cube_difference",
                a.toDouble(),
                b.toDouble()
            )
        }

        SpacerSmall()

        Text(
            text = result,
            fontSize = 12.sp,
            color = Color.White,
            textAlign = TextAlign.Center
        )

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
            .padding(4.dp)
            .size(width = 78.dp, height = 42.dp)
    ) {
        Text(
            text = text,
            fontSize = 12.sp,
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
            .padding(3.dp)
            .size(width = 72.dp, height = 52.dp),
        textStyle = androidx.compose.ui.text.TextStyle(
            fontSize = 14.sp,
            color = Color.White
        ),
        singleLine = true
    )
}

@Composable
fun SpacerSmall() {
    Box(modifier = Modifier.size(height = 8.dp, width = 1.dp))
}
