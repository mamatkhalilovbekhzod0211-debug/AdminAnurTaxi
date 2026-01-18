package uz.bekhzod0211.adminanurtaxi.navigation


import cafe.adriel.voyager.core.screen.Screen

typealias AppScreen = Screen

interface AppNavigator {
    suspend fun navigate(screen:AppScreen)
    suspend fun replace(screen: AppScreen)
    suspend fun replaceAll(list: List<AppScreen>)
    suspend fun back()

}