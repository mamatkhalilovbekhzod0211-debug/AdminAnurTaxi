package uz.bekhzod0211.adminanurtaxi.core.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import uz.bekhzod0211.adminanurtaxi.login.admin_signup.data.resource.network.AdminSignupApi
import javax.inject.Singleton

@Module(includes = [NetworkModule::class])
@InstallIn(SingletonComponent::class)
class SignupModule {

    @Singleton
    @Provides
    fun providesAdminSignupApi(retrofit: Retrofit): AdminSignupApi {
        return retrofit.create(AdminSignupApi::class.java)
    }
}