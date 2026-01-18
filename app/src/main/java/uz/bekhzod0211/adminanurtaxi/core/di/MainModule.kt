package uz.bekhzod0211.adminanurtaxi.core.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import uz.bekhzod0211.adminanurtaxi.main.home.data.resource.network.MainApi
import javax.inject.Singleton

@Module(includes = [NetworkModule::class])
@InstallIn(SingletonComponent::class)
class MainModule {

    @Singleton
    @Provides
    fun providesMainApi(retrofit: Retrofit): MainApi =
        retrofit.create(MainApi::class.java)
}