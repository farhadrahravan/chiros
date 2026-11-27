package com.example.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.domain.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.cheiroDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "cheiro_preferences"
)

data class SavedChartPreferences(
    val birthDay: Int = 14,
    val birthMonth: Int = 7,
    val birthYear: Int = 1994,
    val fullName: String = "Ada Lovelace",
    val partnerDay: Int = 10,
    val partnerMonth: Int = 12,
    val partnerYear: Int = 1815,
    val partnerName: String = "Nikola Tesla",
    val themeMode: ThemeMode = ThemeMode.DARK
)

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val BIRTH_DAY = intPreferencesKey("birth_day")
        val BIRTH_MONTH = intPreferencesKey("birth_month")
        val BIRTH_YEAR = intPreferencesKey("birth_year")
        val FULL_NAME = stringPreferencesKey("full_name")
        val PARTNER_DAY = intPreferencesKey("partner_day")
        val PARTNER_MONTH = intPreferencesKey("partner_month")
        val PARTNER_YEAR = intPreferencesKey("partner_year")
        val PARTNER_NAME = stringPreferencesKey("partner_name")
        val THEME_MODE = stringPreferencesKey("theme_mode")
    }

    val preferencesFlow: Flow<SavedChartPreferences> = context.cheiroDataStore.data.map { prefs ->
        val themeStr = prefs[Keys.THEME_MODE] ?: ThemeMode.DARK.name
        val themeMode = runCatching { ThemeMode.valueOf(themeStr) }.getOrDefault(ThemeMode.DARK)
        SavedChartPreferences(
            birthDay = prefs[Keys.BIRTH_DAY] ?: 10,
            birthMonth = prefs[Keys.BIRTH_MONTH] ?: 12,
            birthYear = prefs[Keys.BIRTH_YEAR] ?: 1994,
            fullName = prefs[Keys.FULL_NAME] ?: "Ada Lovelace",
            partnerDay = prefs[Keys.PARTNER_DAY] ?: 10,
            partnerMonth = prefs[Keys.PARTNER_MONTH] ?: 7,
            partnerYear = prefs[Keys.PARTNER_YEAR] ?: 1856,
            partnerName = prefs[Keys.PARTNER_NAME] ?: "Nikola Tesla",
            themeMode = themeMode
        )
    }

    suspend fun savePrimaryChart(day: Int, month: Int, year: Int, name: String) {
        context.cheiroDataStore.edit { prefs ->
            prefs[Keys.BIRTH_DAY] = day
            prefs[Keys.BIRTH_MONTH] = month
            prefs[Keys.BIRTH_YEAR] = year
            prefs[Keys.FULL_NAME] = name
        }
    }

    suspend fun savePartnerChart(day: Int, month: Int, year: Int, name: String) {
        context.cheiroDataStore.edit { prefs ->
            prefs[Keys.PARTNER_DAY] = day
            prefs[Keys.PARTNER_MONTH] = month
            prefs[Keys.PARTNER_YEAR] = year
            prefs[Keys.PARTNER_NAME] = name
        }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.cheiroDataStore.edit { prefs ->
            prefs[Keys.THEME_MODE] = mode.name
        }
    }
}
