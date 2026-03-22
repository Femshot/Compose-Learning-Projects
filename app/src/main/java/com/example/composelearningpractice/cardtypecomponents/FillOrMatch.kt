package com.example.composelearningpractice.cardtypecomponents

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun FillOrMatchSize(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .padding(30.dp)
            .fillMaxSize() // The Box fills 50% of the Surface's max size
            .background(Color.Blue),
        contentAlignment = Alignment.Center
    ) {

//        Canvas(
//            modifier = Modifier.matchParentSize()
//        ) {
//            // Draw a red border that is the size of the Box (i.e., the Text)
//            drawRect(Color.Red, style = Stroke(width = 4.dp.toPx()))
//        }
//        Spacer(Modifier
//            .fillMaxSize()
//            .background(Color.Yellow.copy(alpha = .6f))
//        )
    }
}