package com.example.composelearningpractice.buttonComponents

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Counter(modifier: Modifier = Modifier) {
    var count: Int by remember { mutableIntStateOf(0) }
    var isSwitchTo100 by remember { mutableStateOf(false) }
    var isOn by remember { mutableStateOf(false) }
    var choice by remember { mutableStateOf("A") }

    Box( modifier = modifier
        .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "$count",
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(20.dp))
            Row {
                Button(onClick = {count--}) {
                    Text(text = "Decrease")
                }
                Spacer(Modifier.width(10.dp))
                Button(onClick = {count++}) {
                    Text(text = "Increase")
                }
            }
            Spacer(modifier = Modifier.height(30.dp))
            Switch(
                checked = isSwitchTo100,
                onCheckedChange = {
                    isSwitchTo100 = it
                    count =  if (it) 100 else 0
                }
            )
            Spacer(modifier = Modifier.height(20.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(choice == "A", { choice = "A" })
                Text("A", fontSize = 20.sp)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(choice == "B", { choice = "B" })
                Text("B", fontSize = 20.sp)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(choice == "C", { choice = "C" })
                Text("C", fontSize = 20.sp)
            }
            Checkbox(
                checked = isOn,
                onCheckedChange =  { isOn = it }
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    Counter(modifier = Modifier)
}