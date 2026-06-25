package com.example.composelearningpractice.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.composelearningpractice.layouts.SignIn
import com.example.composelearningpractice.layouts.SignUp
import com.example.composelearningpractice.ui.theme.ComposeLearningPracticeTheme

@Composable
fun AppNavigation(
    modifier: Modifier = Modifier
) {
    Authentication()
}

@Composable
fun SignInSignUPAppNavigation() {
    val navController = rememberNavController()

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


@Composable
fun Authentication(
    modifier: Modifier = Modifier
) {
    val navController: NavHostController = rememberNavController()

    NavHost(navController, startDestination = "sign_in") {
        composable("sign_in") {
            GenericScreen(
                screenTitle = "Sign in",
                onNavigate = {
                    navController.navigate("home")
                }
            )
        }
        composable("home") {
            MoviesNavigation()
        }
    }
}

@Composable
fun MoviesNavigation(
    modifier: Modifier = Modifier
) {
    val navController: NavHostController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "movies"
    ) {
        composable("movies") {
            GenericScreen(
                screenTitle = "Movies",
                onNavigate = {
                    // assume logout back to sign-in
                    navController.navigate("sign_in")
                }
            )
        }
    }
}




@Preview
@Composable
private fun TestNavigationPreview1() {
    ComposeLearningPracticeTheme() {
        AppNavigation()
    }
}