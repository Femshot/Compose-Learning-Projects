package com.example.composelearningpractice.layouts.scaffoldcomponents

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun SimpleSnackBar(
    modifier: Modifier = Modifier
) {
    val snackBarHostState = remember { SnackbarHostState() }

    Scaffold(
        snackbarHost = {
            SnackbarHost(
                hostState = snackBarHostState,
                modifier = Modifier.padding(16.dp)
            )
        }
    ) { paddingValues ->
        AlertDialog(
            onDismissRequest = { /*TODO*/ },
            modifier = Modifier.padding(paddingValues),
            confirmButton = {}
        )
    }
}