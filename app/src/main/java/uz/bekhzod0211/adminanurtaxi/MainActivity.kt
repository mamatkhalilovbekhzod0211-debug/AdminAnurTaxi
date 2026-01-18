package uz.bekhzod0211.adminanurtaxi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.lifecycleScope
import cafe.adriel.voyager.navigator.CurrentScreen
import cafe.adriel.voyager.navigator.Navigator
import dagger.hilt.android.AndroidEntryPoint
import jakarta.inject.Inject
import uz.bekhzod0211.adminanurtaxi.login.admin_signup.presentation.ui.AdminSignupScreen
import uz.bekhzod0211.adminanurtaxi.navigation.NavigationHandler
import uz.bekhzod0211.adminanurtaxi.ui.theme.AdminAnurTaxiTheme


@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var navigationHandler: NavigationHandler

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent{
            AdminAnurTaxiTheme {
                Navigator(screen = AdminSignupScreen()){ navigator ->
                    LaunchedEffect(key1 = navigator) {
                        navigationHandler
                            .navBuffer
                            .collect {navArg->
                                navArg.invoke(navigator)
                            }
                    }

                    CurrentScreen()
                }
            }
        }
    }
}

