package com.example.composelearningpractice.imageComponents

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composelearningpractice.R

@Composable
fun RoundImage(modifier: Modifier = Modifier) {
    val imagePaint = painterResource(R.drawable.istockphoto)

    Image(imagePaint, null, modifier = Modifier
        .size(50.dp)
        .clip(CircleShape)
        .background(color = Color.Red)
        .clickable(onClick = { }),
        contentScale = ContentScale.FillBounds
    )
}

@Preview
@Composable
private fun RoundImagePreview() {
    RoundImage()
}