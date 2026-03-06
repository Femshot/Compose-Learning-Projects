package com.example.composelearningpractice.layouts

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composelearningpractice.R

@Preview(showBackground = true)
@Composable
fun LearningConstraintLayout(modifier: Modifier = Modifier) {
    //using Box layout instead since Constraintlayout seems to be having issues
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .height(200.dp)
            .fillMaxWidth()
            .padding(4.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.istockphoto),
            contentDescription = "Image",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth(0.3f)
                .fillMaxHeight(0.5f)
                .align(Alignment.TopStart)
        )
        Text(
            text = "Hello World",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .align(Alignment.CenterStart)
                .fillMaxWidth(0.3f)
                .padding(top = 44.dp)
        )

        Text(
            text = "This is Compose",
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth(0.3f)
        )
        Text(
            text = "This is Compose",
            style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            textAlign = TextAlign.Center,
            modifier = Modifier
                .align(alignment = Alignment.TopEnd)
                .fillMaxWidth(0.7f)
        )
        Text(
            text = "Box Layout",
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .align(alignment = Alignment.TopEnd)
                .fillMaxWidth(0.7f)
                .padding(top = 36.dp)
        )
        Text(
            text = "Box Layout",
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .align(alignment = Alignment.CenterEnd)
                .fillMaxWidth(0.7f)
                .padding(bottom = 32.dp)
        )
//        Column(
//            modifier = Modifier
//                .align(alignment = Alignment.TopEnd)
//                .padding(4.dp)
//                .background(color = Color.LightGray)
//                .fillMaxWidth(0.7f)
//                .fillMaxHeight()
//        ) { }



    }
}