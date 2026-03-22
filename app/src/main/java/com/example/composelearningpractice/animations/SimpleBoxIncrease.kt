package com.example.composelearningpractice.animations

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composelearningpractice.ui.theme.ComposeLearningPracticeTheme

@Composable
fun SimpleBoxIncrease(modifier: Modifier = Modifier) {
    /**
     * changing the size of the box itself through a size state value
     * size is directly affecting the box component's attribute
     **/
    var sizeState by remember { mutableStateOf(200.dp) }
    val size by animateDpAsState(
        targetValue = sizeState,
        animationSpec = tween(
            durationMillis = 500,
            easing = FastOutSlowInEasing
        )
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(size)
            .background(Color.Blue)
    ) {
        Button(onClick = { sizeState += 30.dp }) {
            Text("Increase")
        }
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun SimpleBoxIncreasePreview() {
    ComposeLearningPracticeTheme {
        SimpleBoxIncrease()
    }
}