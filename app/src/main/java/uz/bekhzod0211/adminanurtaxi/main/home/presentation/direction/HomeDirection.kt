package uz.bekhzod0211.adminanurtaxi.main.home.presentation.direction

import uz.bekhzod0211.adminanurtaxi.main.home.presentation.viewmodel.HomeContract
import uz.bekhzod0211.adminanurtaxi.navigation.AppNavigator
import javax.inject.Inject

class HomeDirection @Inject constructor(
    private val appNavigator: AppNavigator
) : HomeContract.Direction{
}