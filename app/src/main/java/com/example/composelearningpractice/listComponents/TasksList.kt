package com.example.composelearningpractice.listComponents

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Task(
    val title : String,
    val description : String
)


@Composable
fun TaskListStartScreen(modifier: Modifier = Modifier){
    val context = LocalContext.current
    val tasks = listOf(
        Task(
            "Call Bolanle",
            "Prep session with Bolanle"
        ),

        Task(
            "Finished project",
            "Complete Jetpack Compose project."
        ),

        Task(
            "Read a Book.",
            "Finish Jetpack Compose Chapter 1."
        )
    )

    Column{
        TaskListScreen(modifier = modifier, tasks = tasks) { clickedTask ->
            Toast.makeText(
                context,
                "Clicked Task : ${clickedTask.title}",
                Toast.LENGTH_SHORT
            ).show()
        }
        Spacer(modifier = Modifier.height(10.dp))
        DynamicList()
    }
}

@Composable
fun TaskItem(taskItem: Task, onClick : (Task) -> Unit){
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick(taskItem) },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF5AEAE)
        )
    ){
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp)
                .background(Color.Transparent)
        ){
            Text(
                text = taskItem.title,
                fontSize = 24.sp,
                color = Color.Red
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = taskItem.description,
                fontSize = 18.sp,
                color = Color(0xFF8C0707)
            )
        }
    }
}


@Composable
fun TaskListScreen(
    modifier: Modifier = Modifier,
    tasks : List<Task>,
    onItemClick : (Task) -> Unit
 ) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxWidth()
            .padding(12.dp)
            .fillMaxHeight(0.6f)
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(15.dp)
        ) {
            items(tasks) { task ->
                TaskItem(taskItem = task, onClick = onItemClick)
            }
        }
    }
}

@Composable
fun DynamicList() {
    var fruits = remember { mutableStateListOf<String>("Apple", "Banana", "Pineapple") }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = { fruits.add("Orange") }
        ) { Text("Add Orange") }

        LazyColumn {
            items(fruits) { fruit -> Text(fruit) }
        }
    }
}



@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    TaskListStartScreen()
}