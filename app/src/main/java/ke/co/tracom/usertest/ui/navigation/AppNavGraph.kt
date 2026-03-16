package ke.co.tracom.usertest.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ke.co.tracom.usertest.ui.screens.MainScreen
import ke.co.tracom.usertest.ui.screens.UserDetailScreen
import ke.co.tracom.usertest.ui.screens.UserListScreen

@Composable
fun AppNavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "main"
    ) {

        composable("users") {
            UserListScreen(navController)
        }

        composable("main") {
            MainScreen(navController)
        }

        composable("details/{name}") { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name")
            UserDetailScreen(name ?: "")
        }
    }
}