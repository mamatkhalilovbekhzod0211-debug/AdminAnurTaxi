package uz.bekhzod0211.adminanurtaxi.core.di

import android.content.Context
import com.chuckerteam.chucker.api.ChuckerInterceptor
import com.google.gson.Gson
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import uz.bekhzod0211.adminanurtaxi.utils.AuthInterceptor
import uz.bekhzod0211.adminanurtaxi.utils.Constants.BASE_URL
import uz.bekhzod0211.adminanurtaxi.utils.NetworkHelper
import uz.bekhzod0211.adminanurtaxi.utils.TokenProvider
import uz.bekhzod0211.anurtaxi.core.cache.PreferencesManager
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Singleton
    @Provides
    fun createGson(): GsonConverterFactory{
        return GsonConverterFactory.create(Gson().newBuilder().setLenient().create())
    }

    @Singleton
    @Provides
    fun providesNetworkConnectivityHelper(@ApplicationContext context: Context): NetworkHelper {
        return NetworkHelper(context)
    }



    @Singleton
    @Provides
    fun provideRetrofit(
        factory: GsonConverterFactory,
        okHttpClient: OkHttpClient
    ): Retrofit {
        return Retrofit
            .Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(factory)
            .client(okHttpClient)
            .build()
    }

    @Singleton
    @Provides
    fun provideOkHttpClient(
        interceptor: ChuckerInterceptor,
        authInterceptor: AuthInterceptor
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor(interceptor)
            .addInterceptor(authInterceptor)
            .addInterceptor(
                HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BODY
                }
            )
            .build()
    }

    @Singleton
    @Provides
    fun provideInterceptor(): Interceptor {
        return Interceptor {
            val request = it.request().newBuilder()
                .header("Authorization","")
                .build()

            it.withConnectTimeout(5, TimeUnit.MINUTES)
            it.withReadTimeout(5, TimeUnit.MINUTES)
            it.withWriteTimeout(5, TimeUnit.MINUTES)


            val response = it.proceed(
                request
            )


            response
        }
    }


    @Singleton
    @Provides
    fun provideChuckerInterceptor(
        @ApplicationContext
        context: Context
    ): ChuckerInterceptor =
        ChuckerInterceptor
            .Builder(context)
            .build()


    @Provides
    @Singleton
    fun provideTokenProvider(
        preferencesManager: PreferencesManager
    ): TokenProvider = TokenProvider(
        preferencesManager
    )
}