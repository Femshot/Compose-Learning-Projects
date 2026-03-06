package com.example.composelearningpractice.buttonComponents

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.composelearningpractice.R

@Composable
fun SimpleFAB(modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxSize()
    ) {
        FloatingActionButton(
            onClick = {}
        ) {
            Icon(
             painter = painterResource(id = R.drawable.outline_align_flex_center_24),
                contentDescription = "Add"
            )
        }


    }
}

@Composable
fun MenuFAB(modifier: Modifier = Modifier) {

}

@Preview(showBackground = true)
@Composable
private fun TestFABs() {
    SimpleFAB()
}