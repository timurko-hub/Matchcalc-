package com.example.watchmath.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.watchmath.MathEngine

@Composable
fun CalculatorScreen() {
    var text by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "WatchMath")
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = text)
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = result)
        Spacer(modifier = Modifier.height(16.dp))

        Row {
            Button(onClick = { text += "1" }) { Text("1") }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = { text += "2" }) { Text("2") }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = { text += "3" }) { Text("3") }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row {
            Button(onClick = { text += "+" }) { Text("+") }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = { text += "-" }) { Text("-") }
            Spacer(modifier = Modifier.width(8.dp))
            Button(onClick = {
                result = MathEngine.calculate(text)
            }) { Text("=") }
        }
    }
}
