package uz.bekhzod0211.adminanurtaxi.core.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import uz.bekhzod0211.adminanurtaxi.login.admin_signup.presentation.direction.AdminSignupDirection
import uz.bekhzod0211.adminanurtaxi.login.admin_signup.presentation.viewmodel.AdminSignupContract
import uz.bekhzod0211.adminanurtaxi.main.home.presentation.direction.HomeDirection
import uz.bekhzod0211.adminanurtaxi.main.home.presentation.viewmodel.HomeContract
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface DirectionModule {

    @[Binds Singleton]
    fun bindAdminSignupDirection(impl: AdminSignupDirection): AdminSignupContract.Direction

    @[Binds Singleton]
    fun bindHomeDirectionI(impl: HomeDirection): HomeContract.Direction
}