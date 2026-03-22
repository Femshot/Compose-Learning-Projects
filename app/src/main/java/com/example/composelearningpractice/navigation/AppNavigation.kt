package com.example.composelearningpractice.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.composelearningpractice.layouts.SignIn
import com.example.composelearningpractice.layouts.SignUp

@Composable
fun AppNavigation(
    navHostController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(navController = navHostController, startDestination = "") {
    }
}

@Composable
fun SignInSignUPAppNavigation() {
    val navController = rememberNavController()

    navController.currentBackStackEntry
    NavHost(navController, startDestination = "main") {
        composable("main") {
            SignUp( navigate = { route ->
                navController.navigate(route)
            })
        }
        composable("second/{name}",
//            arguments = listOf(
//                navArgument(name = "name") {
//                    type = NavType.StringType
//                    defaultValue = "Fish"
//                }
//            )
        ) {
            val name = it.arguments?.getString("name")
            SignIn(name = name)
        }
    }
}
