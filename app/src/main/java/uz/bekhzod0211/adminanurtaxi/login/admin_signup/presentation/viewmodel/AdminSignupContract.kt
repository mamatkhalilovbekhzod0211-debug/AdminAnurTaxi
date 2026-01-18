package uz.bekhzod0211.adminanurtaxi.login.admin_signup.presentation.viewmodel

import org.orbitmvi.orbit.ContainerHost

interface AdminSignupContract {
    sealed interface Intent {
        data class EnterButtonClicked(
            val fullName: String,
            val phone: String,
            val password: String
            ): Intent
    }


    interface ViewModel : ContainerHost<UiState,SideEffect>{
        fun onEventDispatcher(intent: Intent)
    }

    sealed class UiState {
        object Init: UiState()
    }

    sealed interface SideEffect {
        data class Toast(val message: String): SideEffect
    }

    interface Direction {
        suspend fun openMainScreen()
    }
}