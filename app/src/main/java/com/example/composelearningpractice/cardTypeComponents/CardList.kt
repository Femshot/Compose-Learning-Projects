package com.example.composelearningpractice.cardTypeComponents

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Wallpapers
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composelearningpractice.R
import com.example.composelearningpractice.ui.theme.ComposeLearningPracticeTheme
import kotlin.collections.forEach
import kotlin.collections.isNotEmpty

class User(val image: Painter, val text: String)

@Composable
fun SingleCard(user: User, selected: Boolean, onSelect: (User) -> Unit) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        shadowElevation = 8.dp,
        border = BorderStroke(0.5.dp, color = Color.Black)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start,
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
        ) {
            Image(
                painter = user.image,
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier
                    .padding(end = 12.dp)
                    .width(100.dp)
                    .clip(shape = MaterialTheme.shapes.medium)
            )
            Text(
                user.text,
                style = MaterialTheme.typography.titleLarge
            )
            Spacer(Modifier.fillMaxWidth(0.8f))
            RadioButton(
                selected = selected,
                onClick = { onSelect(user) },
//            modifier =
            )
        }
    }

}

@Composable
fun SurveyScreen(modifier: Modifier = Modifier) {
    val users: MutableList<User> = mutableListOf(
        User(painterResource(R.drawable.istockphoto), "User 1"),
        User(painterResource(R.drawable.istockphoto), "User 2"),
        User(painterResource(R.drawable.istockphoto), "User 3"),
        User(painterResource(R.drawable.istockphoto), "User 4")
    )
    var selectedUser: User? by remember { mutableStateOf(null) }

    Column(
        modifier = modifier
            .padding(horizontal = 4.dp)
    ) {
        if (users.isNotEmpty()) {
            users.forEach {
                SingleCard(
                    user = it,
                    selected = selectedUser == it,
                    onSelect = { user -> selectedUser = user }
                )
                Spacer(Modifier.height(16.dp))
            }
        }

    }
}

@Preview(device = "spec:width=1080px,height=2340px,dpi=440,cutout=punch_hole",
    showBackground = false, showSystemUi = false
)
@Composable
private fun SurveyScreenPreview() {
    ComposeLearningPracticeTheme {
        SurveyScreen()
    }

}
