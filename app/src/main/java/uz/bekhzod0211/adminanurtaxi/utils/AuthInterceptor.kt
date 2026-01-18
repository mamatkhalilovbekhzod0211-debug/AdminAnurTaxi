package uz.bekhzod0211.adminanurtaxi.utils

import jakarta.inject.Inject
import okhttp3.Interceptor
import okhttp3.Response
import kotlin.text.isNullOrEmpty

class AuthInterceptor @Inject constructor(
    private val tokenProvider: TokenProvider
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val requestBuilder = chain.request().newBuilder()

        val token = tokenProvider.getToken()

        if (token.isNotEmpty()) {
            requestBuilder
                .addHeader("Authorization", "Bearer $token")
        }

        return chain.proceed(requestBuilder.build())
    }
}