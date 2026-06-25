package com.example.composelearningpractice.datastore

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composelearningpractice.ui.theme.ComposeLearningPracticeTheme
import kotlinx.coroutines.launch


@Composable
fun TextMessage(modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
    ) {
        val (text, onTextChange) = remember { mutableStateOf("") }
        val scope = rememberCoroutineScope()
        val preferencesHelper = PreferencesHelper(LocalContext.current)
        val message = remember { mutableStateOf("") }

        LaunchedEffect(key1 = Unit) {
            message.value = preferencesHelper.getMessage()
        }
        // Using produceState to observe changes in message
        // Can only observe changes in state variables, modifications not possible after
//        var message = produceState("") {
//            value = preferencesHelper.getMessage()
//        }


        OutlinedTextField(
            value = text,
            onValueChange = {
                onTextChange(it)
            },
            placeholder = {
                Text( text = "Enter your Message")
            },
            minLines = 4,
            modifier = Modifier
                .fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                scope.launch {
                    preferencesHelper.setMessage(text)
                }
            }
        ) {
            Text("Save Message")
        }

        Spacer(Modifier.height(30.dp))

        Button(
            onClick = {
                scope.launch {
                    message.value = preferencesHelper.getMessage()
                }
            }
        ) {
            Text("Retrieve Message")
        }

        Spacer(Modifier.height(20.dp))

        Text(
            text = message.value,
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp),
        )
    }
}

@Preview
@Composable
private fun TextMessagePreview() {
    ComposeLearningPracticeTheme(
        dynamicColor = false
    ) {
        TextMessage()
    }
}

