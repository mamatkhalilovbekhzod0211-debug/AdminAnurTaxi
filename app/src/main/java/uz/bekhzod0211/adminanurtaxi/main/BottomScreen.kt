package uz.bekhzod0211.adminanurtaxi.main

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.QueryStats
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomScreen(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object Home : BottomScreen("uyga", "Uyga", Icons.Default.Home)
    object Statistic : BottomScreen("statistika", "Statistika", Icons.Default.QueryStats)
    object Analytics : BottomScreen("analitika", "Analitika", Icons.Default.Analytics)
    object Settings : BottomScreen("settings", "Sozlamalar", Icons.Default.Settings)
}