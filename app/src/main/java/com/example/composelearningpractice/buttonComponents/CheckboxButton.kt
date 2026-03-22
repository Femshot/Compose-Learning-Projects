package com.example.composelearningpractice.buttonComponents

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun CheckboxExample() {
    var checked by remember { mutableStateOf(false) }

    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(if (checked) "Subscribed" else "Not Subscribed")
        Checkbox(checked = checked, onCheckedChange = { checked = it })
    }
}

//@Preview
@Composable
private fun CheckButtonPreview() {
    CheckboxExample()
}