package com.example.composelearningpractice.datastore

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.example.composelearningpractice.ui.theme.ComposeLearningPracticeTheme
import com.example.composelearningpractice.ui.theme.Purple40
import com.example.composelearningpractice.ui.theme.Purple80
import kotlinx.coroutines.launch


@Composable
fun BoxBackground(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val preferencesHelper = PreferencesHelper(context)
//    var darkMode by remember { mutableStateOf(false) }

    // Using collectAsState to observe changes in darkMode preferences
    val darkMode by preferencesHelper.isDarkMode.collectAsState(initial = false)
    val backgroundColor = if (darkMode) Purple40 else Purple80
    val scope = rememberCoroutineScope()

    // Using LaunchedEffect to observe changes in darkMode preferences
//    LaunchedEffect(Unit) {
//        preferencesHelper.isDarkMode.collect { isDarkMode ->
//            darkMode = isDarkMode
//        }
//    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {
        Switch(
            checked = darkMode,
            onCheckedChange = { isDarkMode ->
//                darkMode = isDarkMode
                scope.launch {
                    preferencesHelper.setDarkMode(isDarkMode)
                }
            },
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = Color.Gray,
                uncheckedThumbColor = Color.Gray,
                uncheckedTrackColor = Color.White,
            )
        )
    }
}

@Preview
@Composable
private fun BoxBackgroundPreview() {
    ComposeLearningPracticeTheme(
        dynamicColor = false
    ) {
        BoxBackground()
    }
}