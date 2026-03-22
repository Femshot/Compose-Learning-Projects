package com.example.composelearningpractice.navigation
// 👉 Imports
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument

@Composable
fun PrimitiveExampleApp() {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "first_screen") {
        // First Screen
        composable("first_screen") {
            FirstScreenPrimitive(navController)
        }

        // Second Screen with arguments
        composable(
            route = "second_screen/{username}/{score}",
            arguments = listOf(
                navArgument("username") { type = NavType.StringType },
                navArgument("score") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val username = backStackEntry.arguments?.getString("username")
            val score = backStackEntry.arguments?.getInt("score")
            SecondScreenPrimitive(username, score)
        }
    }
}

@Composable
fun FirstScreenPrimitive(navController: NavHostController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("👋 Welcome! Let's pass some data", style = MaterialTheme.typography.titleLarge)

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                val username = "Temidayo"
                val score = 85
                navController.navigate("second_screen/$username/$score")
            }
        ) {
            Text("Go to Second Screen")
        }
    }
}

@Composable
fun SecondScreenPrimitive(username: String?, score: Int?) {
    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Welcome, $username!", style = MaterialTheme.typography.titleLarge)
        Text("Your score is $score", style = MaterialTheme.typography.bodyLarge)
    }
}
