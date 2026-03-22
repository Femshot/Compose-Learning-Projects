package com.example.composelearningpractice.textcomponents

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.text.selection.DisableSelection
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun TwoTexts(modifier: Modifier = Modifier, text1: String, text2: String) {
    Row(modifier = modifier.height(IntrinsicSize.Min)) {
        Text(
            modifier = Modifier
                .weight(1f)
                .padding(start = 4.dp)
                .wrapContentWidth(Alignment.Start)
            ,
            text = text1
        )
        VerticalDivider(
            color = Color.Black,
            modifier = Modifier.fillMaxHeight().width(1.dp)
        )
        Text(
            modifier = Modifier
                .weight(1f)
                .padding(end = 4.dp)
                .wrapContentWidth(Alignment.End),

            text = text2
        )
    }
}

@Composable
fun TestTextComponents(modifier: Modifier = Modifier) {
    // Create area for selectable texts
    SelectionContainer {
        Column(modifier = modifier) {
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
//    TestTextComponents()
    TwoTexts(text1 = "Hi", text2 = "there")
}