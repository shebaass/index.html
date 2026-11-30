package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AmbientVibe
import com.example.model.AppLanguage
import com.example.model.CityId
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.homeyDataStore: DataStore<Preferences> by preferencesDataStore(name = "homey_prefs")

data class UserPreferences(
  val selectedCity: CityId = CityId.SF,
  val language: AppLanguage = AppLanguage.EN,
  val isDarkTheme: Boolean = true,
  val quoteIndex: Int = 0,
  val ambientVibe: AmbientVibe = AmbientVibe.HORIZON,
  val musicVolume: Float = 0.4f,
)

class PreferencesRepository(private val context: Context) {

  private object Keys {
    val CITY_CODE = stringPreferencesKey("city_code")
    val LANG_CODE = stringPreferencesKey("lang_code")
    val DARK_THEME = booleanPreferencesKey("dark_theme")
    val QUOTE_INDEX = intPreferencesKey("quote_index")
    val AMBIENT_VIBE = stringPreferencesKey("ambient_vibe")
    val MUSIC_VOLUME = floatPreferencesKey("music_volume")
  }

  val preferencesFlow: Flow<UserPreferences> =
    context.homeyDataStore.data.map { prefs ->
      UserPreferences(
        selectedCity = CityId.fromCode(prefs[Keys.CITY_CODE]),
        language = AppLanguage.fromCode(prefs[Keys.LANG_CODE]),
        isDarkTheme = prefs[Keys.DARK_THEME] ?: true,
        quoteIndex = (prefs[Keys.QUOTE_INDEX] ?: 0).coerceIn(0, SeedData.upliftQuotes.lastIndex),
        ambientVibe = AmbientVibe.fromKey(prefs[Keys.AMBIENT_VIBE]),
        musicVolume = (prefs[Keys.MUSIC_VOLUME] ?: 0.4f).coerceIn(0.05f, 1.0f),
      )
    }

  suspend fun setCity(city: CityId) {
    context.homeyDataStore.edit { it[Keys.CITY_CODE] = city.code }
  }

  suspend fun setLanguage(language: AppLanguage) {
    context.homeyDataStore.edit { it[Keys.LANG_CODE] = language.code }
  }

  suspend fun setDarkTheme(isDark: Boolean) {
    context.homeyDataStore.edit { it[Keys.DARK_THEME] = isDark }
  }

  suspend fun setQuoteIndex(index: Int) {
    context.homeyDataStore.edit { it[Keys.QUOTE_INDEX] = index }
  }

  suspend fun setAmbientVibe(vibe: AmbientVibe) {
    context.homeyDataStore.edit { it[Keys.AMBIENT_VIBE] = vibe.key }
  }

  suspend fun setMusicVolume(volume: Float) {
    context.homeyDataStore.edit { it[Keys.MUSIC_VOLUME] = volume.coerceIn(0.05f, 1.0f) }
  }
}
