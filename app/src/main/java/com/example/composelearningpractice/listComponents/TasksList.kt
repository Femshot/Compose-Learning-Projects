package com.example.composelearningpractice.listComponents

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class Task(
    val title : String,
    val description : String
)


@Composable
fun TaskListStartScreen(modifier: Modifier = Modifier){
    val context = LocalContext.current
    val tasks = mutableStateListOf(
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
    val showTaskAsToast: (Task) -> Unit = { clickedTask ->
        Toast.makeText(
            context,
            "Clicked Task : ${clickedTask.title}",
            Toast.LENGTH_SHORT
        ).show()
    }

    val removeTask: (Task) -> Unit = { clickedTask ->
        tasks.remove(clickedTask)
    }


    TaskListScreen(
        tasks = tasks,
        onItemClick = showTaskAsToast,
        onRemoveClick = removeTask,
        modifier = modifier,
    )
}

@Composable
fun TaskListScreen(
    tasks : List<Task>,
    onItemClick : (Task) -> Unit,
    onRemoveClick : (Task) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(12.dp)
        ,
        verticalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        items(tasks) { task ->
            TaskItem(
                taskItem = task,
                onCardClick = onItemClick,
                onRemoveButtonClick = onRemoveClick
            )
        }
    }
}

@Composable
fun TaskItem(
    taskItem: Task,
    onCardClick : (Task) -> Unit,
    onRemoveButtonClick: (Task) -> Unit,
    modifier: Modifier = Modifier
){
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onCardClick(taskItem) },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFF5AEAE)
        )
    ){
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .background(Color.Transparent)
                    .weight(2f)
            ) {
                Text(
                    text = taskItem.title,
                    fontSize = MaterialTheme.typography.titleMedium.fontSize,
                    color = Color.Red
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = taskItem.description,
                    fontSize = MaterialTheme.typography.bodyMedium.fontSize,
                    color = Color(0xFF8C0707)
                )
            }

            Button(
                onClick = { onRemoveButtonClick(taskItem) },
                modifier = Modifier.width(100.dp)
                ,
            ) {
                Text(text = "Remove")
            }
        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    TaskListStartScreen(
        modifier = Modifier
            .statusBarsPadding()
            .safeDrawingPadding()
    )
}