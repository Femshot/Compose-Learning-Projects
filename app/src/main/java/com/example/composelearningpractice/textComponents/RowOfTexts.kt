package com.example.composelearningpractice.textComponents

import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview


@Composable
fun RowOfText() {
    LazyRow {
        this.item {
            for (i in "okay ".repeat(20).split(" ")) {
                Text(" $i ")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun RowOfTextPreview() {
    RowOfText()
}
