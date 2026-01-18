package uz.bekhzod0211.adminanurtaxi.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import cafe.adriel.voyager.core.screen.Screen
import uz.bekhzod0211.adminanurtaxi.main.home.presentation.ui.HomeScreen

class MainScreen : Screen{
    @Composable
    override fun Content() {

        MainScreenContent()
    }
}

@Composable
fun BottomBar(navController: NavHostController) {

    val screens = listOf(
        BottomScreen.Home,
        BottomScreen.Statistic,
        BottomScreen.Analytics,
        BottomScreen.Settings
    )

    NavigationBar {
        val currentRoute = currentRoute(navController)

        screens.forEach { screen ->
            NavigationBarItem(
                selected = currentRoute == screen.route,
                onClick = {
                    navController.navigate(screen.route) {
                        popUpTo(navController.graph.startDestinationId){
                            saveState = true
                        }
                        launchSingleTop = true
                    }
                },
                icon = { Icon(screen.icon, contentDescription = screen.title) },
                label = { Text(screen.title) }
            )
        }
    }
}

@Composable
fun currentRoute(navController: NavHostController): String? {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    return navBackStackEntry?.destination?.route
}


@Composable
fun MainScreenContent() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = { BottomBar(navController) }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "uyga",
            modifier = Modifier.padding(padding)
        ) {
            composable(BottomScreen.Home.route) {
                HomeScreen()
            }
            composable(BottomScreen.Statistic.route) {

            }
            composable(BottomScreen.Analytics.route) {

            }
            composable(BottomScreen.Settings.route) {

            }
        }
    }
}
