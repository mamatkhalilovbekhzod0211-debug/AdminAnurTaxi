package uz.bekhzod0211.adminanurtaxi.main.home.data.resource.network

import retrofit2.Response
import retrofit2.http.GET
import uz.bekhzod0211.adminanurtaxi.main.home.data.model.response.GetAllUsersResponse

interface MainApi {
    @GET("/api/v1/admin/users")
    suspend fun getAllUsers(): Response<GetAllUsersResponse>
}