package uz.bekhzod0211.adminanurtaxi.main.home.domain.repository

import kotlinx.coroutines.flow.Flow
import uz.bekhzod0211.adminanurtaxi.main.home.data.model.response.GetAllUsersResponse

interface HomeRepository {
    suspend fun getAllUsers(): Flow<Result<GetAllUsersResponse>>
}
