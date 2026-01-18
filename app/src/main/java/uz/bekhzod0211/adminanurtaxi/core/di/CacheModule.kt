package uz.bekhzod0211.adminanurtaxi.core.di

import android.content.Context
import android.content.SharedPreferences
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import uz.bekhzod0211.anurtaxi.core.cache.PreferencesManager
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class CacheModule {
    @Provides
    @Singleton
    fun provideSharedPref(
        @ApplicationContext
        context: Context): SharedPreferences =
        context.getSharedPreferences(
            "AdminAnurTaxi",
            Context.MODE_PRIVATE
        )


    @Provides
    @Singleton
    fun providesPreferencesManager(
        @ApplicationContext context: Context
    ): PreferencesManager = PreferencesManager(context)
}