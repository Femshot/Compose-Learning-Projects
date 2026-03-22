package com.example.composelearningpractice.textcomponents

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composelearningpractice.ui.theme.Purple40

@Composable
fun RandomTexts(modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier
            .padding(30.dp)
            .fillMaxSize() // The Box fills 50% of the Surface's max size
            .background(Color.Blue),
        contentAlignment = Alignment.Center
    ) {

        Text("Can you See Me??",
            color = Color.White,
            fontSize = 30.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .size(250.dp)
                .background(Color.DarkGray)
                .offset(y = 50.dp)
                .background(color = Color.Red)
        )

        Text("Half the Screen",
            color = Color.White,
            fontSize = 30.sp,
            textAlign = TextAlign.End,
            modifier = Modifier
                .offset((60).dp, (70).dp)
                .background(Purple40)
                .size(200.dp)
                .offset(y = 70.dp)
        )
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun RandomTextsPreview() {
    RandomTexts()
}