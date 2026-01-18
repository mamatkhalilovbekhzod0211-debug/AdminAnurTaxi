package uz.bekhzod0211.adminanurtaxi.login.admin_signup.data.impl

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import uz.bekhzod0211.adminanurtaxi.login.admin_signup.data.model.request.AdminSignupRequest
import uz.bekhzod0211.adminanurtaxi.login.admin_signup.data.model.response.AdminSignupResponse
import uz.bekhzod0211.adminanurtaxi.login.admin_signup.data.resource.network.AdminSignupApi
import uz.bekhzod0211.adminanurtaxi.login.admin_signup.domain.repository.AdminSignupRepository
import uz.bekhzod0211.adminanurtaxi.utils.NetworkHelper
import uz.bekhzod0211.anurtaxi.core.cache.PreferencesManager
import javax.inject.Inject

class AdminSignupRepositoryImpl @Inject constructor(
    private val api: AdminSignupApi,
    private val networkHelper: NetworkHelper,
    private val pref: PreferencesManager
): AdminSignupRepository{
    override suspend fun signup(
        fullName: String,
        password: String,
        phone: String
    ): Flow<Result<AdminSignupResponse>> = flow {

        if (networkHelper.isNetworkConnected().not()) {
            emit(Result.failure(Throwable("Internet mavjud emas")))
            return@flow
        }

        val response = api.signUp(
            AdminSignupRequest(
                adminSecret = "royaltaxi-admin-2024",
                fullName = fullName,
                password = password,
                phone = phone
            )
        )

        if (response.isSuccessful.not()) {
            try {
                emit(Result.failure(Throwable(response.errorBody()?.string())))
            } catch (e: Exception) {
                emit(Result.failure(Throwable("Server error")))
            }
        }

        val body = response.body()

        if (body == null) {
            emit(Result.failure(Throwable("Body is null")))
            return@flow
        }

        emit(Result.success(body))
        return@flow

    }.catch {
        emit(Result.failure(it))
    }

    override fun saveToken(token: String){
        pref.token = token
    }
}