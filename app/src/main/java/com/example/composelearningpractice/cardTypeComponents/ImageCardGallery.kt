package com.example.composelearningpractice.cardTypeComponents

import androidx.annotation.DrawableRes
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
import androidx.compose.material3.Button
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
fun CardCarousel(
    cardType: @Composable (ImageItem) -> Unit,
    modifier: Modifier = Modifier
) {
    val images: List<ImageItem> = listOf(
        ImageItem(R.drawable.image_1, "Giraffe mother and her child"),
        ImageItem(R.drawable.image_2, "An orange beaked Parrot"),
        ImageItem(R.drawable.image_3, "A tortoise"),
        ImageItem(R.drawable.image_4, "Panda Fox on a tree branch"),
        ImageItem(R.drawable.image_5, "Leopard lying on it's back"),
        ImageItem(R.drawable.image_6, "A Giant Panda, named Po"),
        ImageItem(R.drawable.image_7, "Big Boss Elephant"),
        ImageItem(R.drawable.image_8, "Lion King"),
        ImageItem(R.drawable.image_9, "Mother Cow & calf"),
        ImageItem(R.drawable.image_10, "The mob of Deer"),
        ImageItem(R.drawable.image_11, "Zebra deebra"),
        ImageItem(R.drawable.image_12, "Sexy Fox"),
        ImageItem(R.drawable.image_13, "Tigress, meaniest")
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier.fillMaxSize()
    ) {
        items(images) { item ->
            cardType(item)
        }
    }
}

class ImageItem(
    @param:DrawableRes val imageId: Int,
    val titleDescription: String
)

@Composable
fun ImageCard(
    title: String,
    @DrawableRes imageId: Int,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.size(200.dp),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(2.dp, color = Color.Yellow)
    ) {
        Image(
            painter = painterResource(imageId),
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
    @DrawableRes imageId: Int,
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
                painter = painterResource(imageId),
                contentDescription = title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Spacer(modifier = Modifier
                .matchParentSize()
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

//@Preview(name = "CardWithoutGradient")
@Composable
private fun CardCarouselPreview() {
    CardCarousel(
        cardType = {
            ImageCard(
                title = it.titleDescription,
                imageId = it.imageId
            )
        }
    )
}


//@Preview(name = "CardWithGradient")
@Composable
private fun CardCarousel2Preview() {
    CardCarousel(
        cardType = {
            ImageCard2(
                title = it.titleDescription,
                imageId = it.imageId
            )
        }
    )
}