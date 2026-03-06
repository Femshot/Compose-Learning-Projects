package com.example.composelearningpractice.textComponents

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.selection.DisableSelection
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.BaselineShift
import androidx.compose.ui.text.style.TextGeometricTransform
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp


@Composable
fun TestTextComponents(modifier: Modifier = Modifier) {
    // Create area for selectable texts
    SelectionContainer {
        Column {
            CustomText("Can select me")
            CustomText("Can select me also")
            CustomText("Can select me also")
            DisableSelection {
                CustomText("Can't select me")
            }
            CustomAnnotatedText()
        }
    }
}

@Composable
fun CustomText(text: String = "Hello World!") {
    Text(
        text = text.subSequence(0..<text.count()).toString(),
        fontSize = 36.sp
    )
}

@Composable
fun CustomAnnotatedText(modifier: Modifier = Modifier) {
    val annotated = buildAnnotatedString {
        withStyle(style = SpanStyle(
            color = Color.Red,
            fontSize = 40.sp,
            fontWeight = FontWeight.W700,
            fontStyle = FontStyle.Italic
        )) {
            append("Hello")
        }
        withStyle(
            style = SpanStyle(
                baselineShift = BaselineShift.Subscript,
                textGeometricTransform = TextGeometricTransform(
                    scaleX = 1.2f,
                    skewX = -0.2f
                )
            )
        ) {
            append("World!")
        }
    }
    Text(
        text = annotated,
    )

}

@Preview(showBackground = true)
@Composable
private fun Testing() {
    TestTextComponents()
}