package uz.bekhzod0211.adminanurtaxi.navigation

import cafe.adriel.voyager.navigator.Navigator
import kotlinx.coroutines.flow.Flow

typealias NavigationArg = Navigator.()->Unit
interface NavigationHandler {
    val navBuffer:Flow<NavigationArg>
}