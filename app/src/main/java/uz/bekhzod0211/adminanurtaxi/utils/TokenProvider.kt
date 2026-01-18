package uz.bekhzod0211.adminanurtaxi.utils

import jakarta.inject.Inject
import jakarta.inject.Singleton
import uz.bekhzod0211.anurtaxi.core.cache.PreferencesManager

@Singleton
class TokenProvider @Inject constructor(
    private val prefs: PreferencesManager
) {
//    private var token: String? = null


    fun setToken(newToken: String) {
        prefs.token = newToken
    }

    fun getToken(): String {
        return prefs.token
    }
}