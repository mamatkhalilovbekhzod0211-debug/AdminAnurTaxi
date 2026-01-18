package uz.bekhzod0211.adminanurtaxi.login.admin_signup.presentation.direction

import uz.bekhzod0211.adminanurtaxi.login.admin_signup.presentation.viewmodel.AdminSignupContract
import uz.bekhzod0211.adminanurtaxi.main.MainScreen
import uz.bekhzod0211.adminanurtaxi.main.home.presentation.ui.HomeScreen
import uz.bekhzod0211.adminanurtaxi.navigation.AppNavigator
import javax.inject.Inject

class AdminSignupDirection @Inject constructor(
    private val appNavigator: AppNavigator
): AdminSignupContract.Direction {
    override suspend fun openMainScreen() {
        appNavigator.replace(MainScreen())
    }

}