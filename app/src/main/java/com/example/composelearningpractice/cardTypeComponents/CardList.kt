package com.example.composelearningpractice.cardTypeComponents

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
import androidx.compose.material3.RadioButton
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composelearningpractice.R
import kotlin.collections.forEach
import kotlin.collections.isNotEmpty

class User(val image: Painter, val text: String)

@Composable
fun SingleCard(user: User, selected: Boolean, onSelect: (User) -> Unit) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start,
        //Border & Shadow effect around Row component
        modifier = Modifier
            .fillMaxWidth()
            .height(90.dp)
            .border(
                width = 1.5.dp,
                shape = RoundedCornerShape(15.dp),
                color = Color(0x8DECECEC)
            )
            .padding(1.4.dp)
            .border(
                width = 1.5.dp,
                shape = RoundedCornerShape(13.5.dp),
                color = Color(0xC8E1E1E1)
            )
            .padding(1.5.dp)
            .border(
                width = 1.dp,
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFD2D2D2)
            )
            .padding(1.dp)
            .border(
                width = 0.6.dp,
                color = Color(0xE66B6B6B),
                shape = RoundedCornerShape(10.dp)
            )
            .padding(top = 8.dp, bottom = 8.dp, start = 12.dp),
    ) {
        Image(
            painter = user.image,
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier
                .padding(end = 12.dp)
                .fillMaxHeight(0.9f)
                .width(67.dp)
                .clip(shape = RoundedCornerShape(4.dp))
        )
        Text(user.text, fontWeight = FontWeight.Normal, fontSize = 20.sp)
        Spacer(Modifier.fillMaxWidth(0.8f))
        RadioButton(
            selected = selected,
            onClick = { onSelect(user) },
//            modifier =
        )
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

    Column(modifier = modifier) {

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

@Preview(showBackground = true)
@Composable
private fun SurveyScreenPreview() {
    SurveyScreen()
}
