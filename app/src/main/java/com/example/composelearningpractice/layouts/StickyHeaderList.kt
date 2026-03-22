package com.example.composelearningpractice.layouts

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composelearningpractice.R
import com.example.composelearningpractice.ui.theme.ComposeLearningPracticeTheme

val contacts = listOf(
    "Adaeze Okonkwo",
    "Amara Diallo",
    "Benjamin Nwosu",
    "Chiamaka Eze",
    "Chidi Obi",
    "Chisom Igwe",
    "Cynthia Mensah",
    "Daniel Afolabi",
    "David Kamau",
    "Emeka Okafor",
    "Emmanuel Asante",
    "Fatima Bello",
    "Felix Boateng",
    "Funmi Adeleke",
    "Gift Nwosu",
    "Grace Mwangi",
    "Henry Adeola",
    "Ifeoma Chukwu",
    "Janet Abubakar",
    "Jasmine Owusu",
    "John Osei",
    "Joy Nkemdirim",
    "Kemi Adeyemi",
    "Kenneth Obiora",
    "Kofi Amponsah",
    "Lara Fashola",
    "Linda Otieno",
    "Michael Nnadi",
    "Moses Banda",
    "Ngozi Okeke",
    "Nneka Obi",
    "Obinna Uchenna",
    "Olumide Salami",
    "Patience Musa",
    "Peter Dlamini",
    "Precious Oduya",
    "Prince Osei",
    "Rachel Nkosi",
    "Richard Abiodun",
    "Rose Wanjiku",
    "Samuel Ogbonna",
    "Sandra Ofori",
    "Seun Oladipo",
    "Solomon Mwenda",
    "Sophia Achebe",
    "Stephen Mensah",
    "Taiwo Adebayo",
    "Tobi Lawal",
    "Victor Chibuike",
    "Yewande Coker"
)

@Composable
fun StickyHeaderList(
    contactList: List<String>,
    modifier: Modifier = Modifier
) {
    val groupedList = contactList.groupBy { it[0] }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(top = 8.dp),
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 12.dp, vertical = 12.dp)
    ) {
        // loop through grouped mapping to create sticky headers and corresponding items(names)
        groupedList.forEach { (key, names) ->
            stickyHeader {
               Text(
                   text = key.toString(),
                   style = MaterialTheme.typography.headlineMedium,
                   color = MaterialTheme.colorScheme.primary,
                   modifier = Modifier
                       .fillMaxWidth()
                       .padding(4.dp)
               )
            }
            // use items to loop through and draw the list of names for each group
            items(names) {
                SimpleCard(contact = it)
            }
        }
    }
}

@Composable
fun SimpleCard(
    contact: String,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = MaterialTheme.shapes.medium,
        shadowElevation = 8.dp,
        border = BorderStroke(0.5.dp, color = Color.Black),
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start,
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .background(MaterialTheme.colorScheme.secondaryContainer)
        ) {
            Image(
                painter = painterResource(R.drawable.snaplogo),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier
                    .padding(end = 12.dp)
                    .width(100.dp)
                    .clip(shape = MaterialTheme.shapes.medium)
            )
            Text(
                contact,
                style = MaterialTheme.typography.titleLarge
            )
        }
    }
}

//@Preview(showBackground = true,
//    uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES or android.content.res.Configuration.UI_MODE_TYPE_NORMAL
//)
//@Preview
@Composable
private fun SimpleCardPreview() {
    ComposeLearningPracticeTheme {
        SimpleCard(contact = "Adaeze Okonkwo")
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun StickyHeaderListPreview() {
    ComposeLearningPracticeTheme {
        StickyHeaderList(
            contactList = contacts,
            modifier = Modifier
                .statusBarsPadding()
        )
    }
}