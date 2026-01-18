package uz.bekhzod0211.anurtaxi.core.cache

import android.content.Context
import android.content.SharedPreferences
import android.preference.PreferenceManager
import dagger.hilt.android.qualifiers.ApplicationContext
import jakarta.inject.Inject
import uz.bekhzod0211.adminanurtaxi.utils.Constants.DEFAULT_BOOLEAN
import uz.bekhzod0211.adminanurtaxi.utils.Constants.DEFAULT_STRING
import uz.devmi.usale.core.cache.PreferencesDelegate

class PreferencesManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val preferences by lazy {
        PreferenceManager.getDefaultSharedPreferences(
            context
        )
    }

    fun clearAll() {
        preferences.edit().clear().apply()
    }


    var token by PreferencesDelegate(preferences,TOKEN,DEFAULT_STRING)

    private var preferencesManagerChangeListener: (() -> Unit)? = null
    private val onSharedPreferenceChangeListener =
        SharedPreferences.OnSharedPreferenceChangeListener { sharedPreferences, key -> preferencesManagerChangeListener?.invoke() }

    init {
        preferences.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener)
    }

    fun setDataChangeListener(listener: (() -> Unit)? = null) {
        preferencesManagerChangeListener = listener
    }

    companion object {
        private const val TOKEN = "token"
    }
}