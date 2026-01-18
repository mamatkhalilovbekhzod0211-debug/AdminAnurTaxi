package uz.bekhzod0211.adminanurtaxi.login.admin_signup.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import org.orbitmvi.orbit.annotation.OrbitInternal
import org.orbitmvi.orbit.viewmodel.container
import uz.bekhzod0211.adminanurtaxi.login.admin_signup.domain.repository.AdminSignupRepository
import javax.inject.Inject

@HiltViewModel
class AdminSignupViewmodel @Inject constructor(
    private val repository: AdminSignupRepository,
    private val direction: AdminSignupContract.Direction
): AdminSignupContract.ViewModel , ViewModel(){

    override val container = container<AdminSignupContract.UiState, AdminSignupContract.SideEffect>(
        AdminSignupContract.UiState.Init)



    @OptIn(OrbitInternal::class)
    override fun onEventDispatcher(intent: AdminSignupContract.Intent) {
        when(intent){
            is AdminSignupContract.Intent.EnterButtonClicked->{
                viewModelScope.launch {
                    container.orbit {
                        repository.signup(
                            fullName = intent.fullName,
                            password = intent.password,
                            phone = intent.phone,
                        )
                            .onEach {
                                it.onSuccess {response ->
                                    repository.saveToken(response.token)
                                    direction.openMainScreen()
                                }

                                it.onFailure {e->
                                    Log.e("ERROR",e.message.toString())
                                    intent {
                                        postSideEffect(AdminSignupContract.SideEffect.Toast(e.message.toString()))
                                    }
                                }
                            }
                            .flowOn(Dispatchers.IO)
                            .launchIn(viewModelScope)
                    }
                }
            }
        }
    }


}