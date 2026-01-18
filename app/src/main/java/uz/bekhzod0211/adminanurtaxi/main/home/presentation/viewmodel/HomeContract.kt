package uz.bekhzod0211.adminanurtaxi.main.home.presentation.viewmodel

import org.orbitmvi.orbit.ContainerHost
import uz.bekhzod0211.adminanurtaxi.main.home.data.model.response.GetAllUsersResponse

interface HomeContract {
    sealed interface Intent {
        object LoadData: Intent
    }


    interface ViewModel : ContainerHost<UiState,SideEffect>{
        fun onEventDispatcher(intent: Intent)
    }

    sealed class UiState {
        object Init: UiState()
        data class AllData(val list: GetAllUsersResponse): UiState()
    }

    sealed interface SideEffect {
        data class Toast(val message: String): SideEffect
    }

    interface Direction {

    }
}