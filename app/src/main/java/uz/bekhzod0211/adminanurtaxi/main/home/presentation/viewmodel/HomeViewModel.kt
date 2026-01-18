package uz.bekhzod0211.adminanurtaxi.main.home.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import org.orbitmvi.orbit.Container
import org.orbitmvi.orbit.annotation.OrbitInternal
import org.orbitmvi.orbit.viewmodel.container
import uz.bekhzod0211.adminanurtaxi.main.home.domain.repository.HomeRepository
import uz.bekhzod0211.adminanurtaxi.main.home.presentation.direction.HomeDirection
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: HomeRepository,
    private val direction: HomeContract.Direction
): HomeContract.ViewModel, ViewModel(){
    @OptIn(OrbitInternal::class)
    override fun onEventDispatcher(intent: HomeContract.Intent) {
     when(intent){
         HomeContract.Intent.LoadData->{
             viewModelScope.launch {
                 container.orbit {
                     repository
                         .getAllUsers()
                         .onStart {

                         }
                         .onEach {
                             it.onSuccess {responseItems ->
                                 intent {
                                     reduce {
                                         HomeContract.UiState.AllData(responseItems)
                                     }
                                 }
                             }


                             it.onFailure { e->
                                 intent{
                                     postSideEffect(HomeContract.SideEffect.Toast(e.message.toString()))
                                 }
                                 print(e.message)

                             }


                         }
                         .flowOn(Dispatchers.IO)
                         .launchIn(viewModelScope)
                 }
             }
         }
     }
    }

    override val container = container<HomeContract.UiState, HomeContract.SideEffect>(HomeContract.UiState.Init)
}