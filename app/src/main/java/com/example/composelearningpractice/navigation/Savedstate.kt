package com.example.composelearningpractice.navigation
// Imports
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.*

@Composable
fun SavedStateExampleApp() {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "skills_screen") {
        // First Screen
        composable("skills_screen") {
            SkillsScreen(navController)
        }

        // Second Screen
        composable("summary_screen") {
            SummaryScreen(navController)
        }
    }
}

@Composable
fun SkillsScreen(navController: NavHostController) {
    val skills = listOf("Kotlin", "Jetpack Compose", "UI Design", "Firebase")

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Select your skills (hardcoded for now):", style = MaterialTheme.typography.titleLarge)

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                // Save list to navigation state
                navController.currentBackStackEntry
                    ?.savedStateHandle
                    ?.set("skills_list", skills)

                navController.navigate("summary_screen")
            }
        ) {
            Text("Continue")
        }
    }
}

@Composable
fun SummaryScreen(navController: NavHostController) {
    val skills = navController.previousBackStackEntry
        ?.savedStateHandle
        ?.get<List<String>>("skills_list")

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Your Skills Summary", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))

        skills?.forEach { skill ->
            Text("• $skill", style = MaterialTheme.typography.bodyLarge)
        }

        Spacer(Modifier.height(20.dp))
        Button(onClick = { navController.popBackStack() }) {
            Text("Back")
        }
    }
}
