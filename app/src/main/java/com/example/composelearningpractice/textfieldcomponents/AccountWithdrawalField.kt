package com.example.composelearningpractice.textfieldcomponents

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun BalanceScreen() {
    var currentBalance by remember { mutableIntStateOf(2000) }
    var amount by remember { mutableStateOf("") }
    var showErrorMessage by remember { mutableStateOf(false) }


    Column (
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.height(50.dp))
        Text("Current Balance = $currentBalance")
        Spacer(modifier = Modifier.height(20.dp))
        TextField(
            value = amount,
            onValueChange = {amount = it},
            label = {Text("Enter amount to deduct")},
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = {
            val deductAmount = amount.toIntOrNull() ?: 0
            if (deductAmount > 0 && (currentBalance - deductAmount >= 0)) {
                currentBalance -= deductAmount
                amount = ""
                showErrorMessage = false
            } else {
                showErrorMessage = true
            }
        }) { Text("Deduct Amount") }
        Spacer(modifier = Modifier.height(20.dp))

        AnimatedVisibility(
            visible = showErrorMessage
        ) {
            Text(
                text = "Invalid Operation",
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}


//@Preview(showBackground = true)
@Composable
fun BalanceScreenPreview() {
    BalanceScreen()
}