package uz.bekhzod0211.adminanurtaxi.main.home.data.impl

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import uz.bekhzod0211.adminanurtaxi.main.home.data.model.response.GetAllUsersResponse
import uz.bekhzod0211.adminanurtaxi.main.home.data.resource.network.MainApi
import uz.bekhzod0211.adminanurtaxi.main.home.domain.repository.HomeRepository
import uz.bekhzod0211.adminanurtaxi.utils.NetworkHelper
import javax.inject.Inject

class HomeRepositoryImpl @Inject constructor(
    private val api: MainApi,
    private val networkHelper: NetworkHelper
): HomeRepository{
    override suspend fun getAllUsers(): Flow<Result<GetAllUsersResponse>> = flow {

        if (networkHelper.isNetworkConnected().not()) {
            emit(Result.failure(Throwable("Internet mavjud emas")))
            return@flow
        }

        val response = api.getAllUsers()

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

}