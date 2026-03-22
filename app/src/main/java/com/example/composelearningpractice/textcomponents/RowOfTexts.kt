package com.example.composelearningpractice.textcomponents

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview


@Composable
fun RowOfText() {
    LazyRow(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxSize()
    ) {

        val stringList = "okay ".repeat(20).split(" ")
//        for (i in "okay ".repeat(20).split(" ")) {
//            item {
//                Text(" $i ")
//            }
//        }
        items(items = stringList) {
            Text(" $it ")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun RowOfTextPreview() {
    RowOfText()
}
