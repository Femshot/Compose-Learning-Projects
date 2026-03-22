package com.example.composelearningpractice.listComponents

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun DynamicList() {
    val fruits = remember { mutableStateListOf("Apple", "Banana", "Pineapple") }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = { fruits.add("Orange") }
        ) { Text("Add Orange") }

        LazyColumn {
            items(fruits) { fruit -> Text(fruit) }
        }
    }
}