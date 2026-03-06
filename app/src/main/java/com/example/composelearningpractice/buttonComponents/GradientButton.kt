package com.example.composelearningpractice.buttonComponents

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp



@Composable
fun GradientButton(
    text: String,
    textColor: Color,
    gradient: Brush = Brush.horizontalGradient(
        colors = listOf(
            Color.Red,
            Color.Magenta
        )
    ),
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent
        ),
        contentPadding = PaddingValues(),
        modifier = Modifier
            .background(
                brush = gradient,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(horizontal = 16.dp),
    ) {
        Text(
            text = text,
            color = textColor
        )
    }
}

@Preview
@Composable
private fun ButtonComponentsPreview() {
   Column() {
       GradientButton(
           text = "Button",
           textColor = Color.White
       ) { }
   }
}