package com.example.composelearningpractice.cardTypeComponents

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composelearningpractice.R

@Composable
fun CardCarousel(modifier: Modifier = Modifier) {
    val images: List<ImageItem> = listOf(
        ImageItem(painterResource(R.drawable.image_1), "Giraffe mother and her child"),
        ImageItem(painterResource(R.drawable.image_2), "An orange beaked Parrot"),
        ImageItem(painterResource(R.drawable.image_3), "A tortoise"),
        ImageItem(painterResource(R.drawable.image_4), "Panda Fox on a tree branch"),
        ImageItem(painterResource(R.drawable.image_5), "Leopard lying on it's back"),
        ImageItem(painterResource(R.drawable.image_6), "A Giant Panda, named Po"),
        ImageItem(painterResource(R.drawable.image_7), "Big Boss Elephant"),
        ImageItem(painterResource(R.drawable.image_8), "Lion King"),
        ImageItem(painterResource(R.drawable.image_9), "Mother Cow & calf"),
        ImageItem(painterResource(R.drawable.image_10), "The mob of Deer"),
        ImageItem(painterResource(R.drawable.image_11), "Zebra deebra"),
        ImageItem(painterResource(R.drawable.image_12), "Sexy Fox"),
        ImageItem(painterResource(R.drawable.image_13), "Tigress, meaniest")

    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize()
    ) {
        items(images) { item ->
            ImageCard2(
                title = item.titleDescription,
                image = item.image
            )
        }
    }
}

class ImageItem(val image: Painter, val titleDescription: String)

@Composable
fun ImageCard(
    title: String,
    image: Painter,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.size(200.dp),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(2.dp, color = Color.Yellow)
    ) {
        Image(
            painter = image,
            contentDescription = title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.weight(0.8f))
        Text(
            text = title,
            fontWeight = FontWeight.Light,
            fontStyle = FontStyle.Italic,
            textAlign = TextAlign.Center,
            modifier = Modifier.weight(0.1f).fillMaxWidth()
        )
    }
}

@Composable
fun ImageCard2(
    title: String,
    image: Painter,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.size(200.dp),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(2.dp, color = Color.Yellow)
    ) {

        Box (
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.BottomCenter
        ){
            Image(
                painter = image,
                contentDescription = title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Spacer(modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color.Transparent, Color.Gray),
                        startY = 470f
                    )
                ))
            Text(
                text = title,
                color = Color.Yellow,
                fontWeight = FontWeight.Light,
                fontStyle = FontStyle.Italic,
                textAlign = TextAlign.Center,
                modifier = Modifier.align(Alignment.BottomCenter)
            )
        }
    }
}

@Preview
@Composable
private fun CardCarouselPreview() {
    CardCarousel()
}