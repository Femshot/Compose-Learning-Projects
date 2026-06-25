package com.example.composelearningpractice.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.example.composelearningpractice.ui.theme.ComposeLearningPracticeTheme


enum class StringRoutes{
    AuthGraph,
    SignUp,
    Login,
    MainGraph,
    Home,
    Profile,
    Settings
}


@Composable
fun StringNavigationHost(
    modifier: Modifier = Modifier
) {
    val navController: NavHostController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = StringRoutes.AuthGraph.name
    ) {
        stringAuthGraph(navController)
        stringMainGraph(navController)
    }
}

fun NavGraphBuilder.stringAuthGraph(navController: NavController) {
    navigation(
        startDestination = StringRoutes.SignUp.name,
        route = StringRoutes.AuthGraph.name
    ) {
        composable(StringRoutes.SignUp.name) {
            GenericScreen(
                screenTitle = "Sign Up",
                onNavigate = {
                    navController.navigate(StringRoutes.Login.name)
                }
            )
        }
        composable(StringRoutes.Login.name) {
            GenericScreen(
                screenTitle = "Login",
                onNavigate = {
                    navController.navigate(StringRoutes.MainGraph.name + "/Temidayo") {
                        popUpTo(StringRoutes.AuthGraph.name) {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}

fun NavGraphBuilder.stringMainGraph(navController: NavController) {
    navigation(
        startDestination = "${StringRoutes.Home.name}/{name}",
        route = "${StringRoutes.MainGraph.name}/{name}"
    ) {
        composable(
            "${StringRoutes.Home.name}/{name}",
            arguments = listOf(
                navArgument("name") {
                    type = NavType.StringType
                }
            )
        ) {
            val name = it.arguments?.getString("name")
            GenericScreen(
                screenTitle = "Home $name",
                onNavigate = {
                    navController.navigate(StringRoutes.Profile.name)
                }
            )
        }
//        composable(StringRoutes.Home.name) {
//            Screen(
//                screenTitle = "Home",
//                onNavigate = {
//                    navController.navigate(StringRoutes.Profile.name)
//                }
//            )
//        }
        composable(StringRoutes.Profile.name) {
            GenericScreen(
                screenTitle = "Profile",
                onNavigate = {
                    navController.navigate(StringRoutes.Settings.name)
                }
            )
        }
        composable(StringRoutes.Settings.name) {
            GenericScreen(
                screenTitle = "Settings",
                onNavigate = {
                    navController.navigate(StringRoutes.AuthGraph.name) {
                        popUpTo(StringRoutes.MainGraph.name) {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}


@Preview
@Composable
private fun StringNavigationPreview() {
    ComposeLearningPracticeTheme() {
        StringNavigationHost()
    }
}