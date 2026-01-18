package uz.bekhzod0211.adminanurtaxi.login.admin_signup.domain.repository

import kotlinx.coroutines.flow.Flow
import uz.bekhzod0211.adminanurtaxi.login.admin_signup.data.model.response.AdminSignupResponse

interface AdminSignupRepository {
    suspend fun signup(fullName: String, password: String, phone: String): Flow<Result<AdminSignupResponse>>
    fun saveToken(token: String)
}