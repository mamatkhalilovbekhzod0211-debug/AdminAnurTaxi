package uz.bekhzod0211.adminanurtaxi.login.admin_signup.data.resource.network

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST
import uz.bekhzod0211.adminanurtaxi.login.admin_signup.data.model.request.AdminSignupRequest
import uz.bekhzod0211.adminanurtaxi.login.admin_signup.data.model.response.AdminSignupResponse

interface AdminSignupApi {
    @POST("/api/v1/auth/admin/signup")
    suspend fun signUp(@Body request: AdminSignupRequest): Response<AdminSignupResponse>
}