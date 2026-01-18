package uz.bekhzod0211.adminanurtaxi.core.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import uz.bekhzod0211.adminanurtaxi.login.admin_signup.data.impl.AdminSignupRepositoryImpl
import uz.bekhzod0211.adminanurtaxi.login.admin_signup.domain.repository.AdminSignupRepository
import uz.bekhzod0211.adminanurtaxi.main.home.data.impl.HomeRepositoryImpl
import uz.bekhzod0211.adminanurtaxi.main.home.domain.repository.HomeRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @[Binds Singleton]
    abstract fun bindAdminSignupRepository(impl: AdminSignupRepositoryImpl): AdminSignupRepository

    @[Binds Singleton]
    abstract fun bindHomeRepository(impl: HomeRepositoryImpl): HomeRepository

}