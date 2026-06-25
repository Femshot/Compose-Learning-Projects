package com.example.composelearningpractice.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.composelearningpractice.ui.theme.ComposeLearningPracticeTheme
import kotlinx.serialization.Serializable


sealed interface ObjectRoutes {
    @Serializable
    data object AuthGraph : ObjectRoutes
    @Serializable
    data object SignUp : ObjectRoutes
    @Serializable
    data object Login : ObjectRoutes
    @Serializable
    data class MainGraph(val name: String) : ObjectRoutes
    @Serializable
    data class Home(val name: String) : ObjectRoutes
    @Serializable
    data object Profile : ObjectRoutes
    @Serializable
    data object Settings : ObjectRoutes
}


@Composable
fun ObjectNavigationHost(
    modifier: Modifier = Modifier
) {
    val navController: NavHostController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ObjectRoutes.AuthGraph
    ) {
        objectAuthGraph(navController)
        objectMainGraph(navController)
    }
}

fun NavGraphBuilder.objectAuthGraph(navController: NavController) {
    navigation<ObjectRoutes.AuthGraph>(
        startDestination = ObjectRoutes.SignUp
    ) {
        composable<ObjectRoutes.SignUp> {
            GenericScreen(
                screenTitle = "Sign Up",
                onNavigate = {
                    navController.navigate(ObjectRoutes.Login)
                }
            )
        }

        composable<ObjectRoutes.Login>{
            GenericScreen(
                screenTitle = "Login",
                onNavigate = {
                    navController.navigate(ObjectRoutes.MainGraph("Oluwafemi")) {
                        popUpTo<ObjectRoutes.AuthGraph> {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}

fun NavGraphBuilder.objectMainGraph(navController: NavController) {
    navigation<ObjectRoutes.MainGraph>(
        startDestination = ObjectRoutes.Home::class
    ) {
        composable<ObjectRoutes.Home> {
            val mainGraphObj = it.toRoute<ObjectRoutes.MainGraph>()

            val homeObj = it.toRoute<ObjectRoutes.Home>()

            GenericScreen(
                screenTitle = "Home ${mainGraphObj.name}",
                onNavigate = {
                    navController.navigate(ObjectRoutes.Profile)
                }
            )
        }
        composable<ObjectRoutes.Profile> {
            GenericScreen(
                screenTitle = "Profile",
                onNavigate = {
                    navController.navigate(ObjectRoutes.Settings)
                }
            )
        }
        composable<ObjectRoutes.Settings> {
            GenericScreen(
                screenTitle = "Settings",
                onNavigate = {
                    navController.navigate(ObjectRoutes.AuthGraph) {
                        popUpTo<ObjectRoutes.MainGraph> {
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
private fun ObjectNavigationPreview() {
    ComposeLearningPracticeTheme() {
        ObjectNavigationHost()
    }
}
