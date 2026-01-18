package uz.bekhzod0211.adminanurtaxi.core.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton
import uz.bekhzod0211.adminanurtaxi.navigation.AppNavigator
import uz.bekhzod0211.adminanurtaxi.navigation.NavigationDispatcher
import uz.bekhzod0211.adminanurtaxi.navigation.NavigationHandler

@Module
@InstallIn(SingletonComponent::class)
interface NavigationModule {

    @Binds
    @Singleton
    fun bindNavigationHandler(impl: NavigationDispatcher): NavigationHandler

    @Binds
    @Singleton
    fun bindAppNavigator(impl: NavigationDispatcher): AppNavigator
}