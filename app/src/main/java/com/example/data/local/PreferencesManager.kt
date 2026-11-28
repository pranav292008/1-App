package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.PracticeMode
import com.example.data.model.SolutionMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.vaultDataStore: DataStore<Preferences> by preferencesDataStore(name = "hsc_vault_prefs")

data class UserPrefs(
    val darkMode: Boolean? = null,
    val practiceMode: PracticeMode = PracticeMode.MCQ,
    val solutionMode: SolutionMode = SolutionMode.DETAILED
)

class PreferencesManager(private val context: Context) {
    private val keyDarkMode = booleanPreferencesKey("dark_mode")
    private val keyPracticeMode = stringPreferencesKey("practice_mode")
    private val keySolutionMode = stringPreferencesKey("solution_mode")

    val prefsFlow: Flow<UserPrefs> = context.vaultDataStore.data.map { prefs ->
        UserPrefs(
            darkMode = prefs[keyDarkMode],
            practiceMode = PracticeMode.fromKey(prefs[keyPracticeMode] ?: PracticeMode.MCQ.key),
            solutionMode = SolutionMode.fromKey(prefs[keySolutionMode] ?: SolutionMode.DETAILED.key)
        )
    }

    suspend fun setDarkMode(enabled: Boolean) {
        context.vaultDataStore.edit { it[keyDarkMode] = enabled }
    }

    suspend fun setPracticeMode(mode: PracticeMode) {
        context.vaultDataStore.edit { it[keyPracticeMode] = mode.key }
    }

    suspend fun setSolutionMode(mode: SolutionMode) {
        context.vaultDataStore.edit { it[keySolutionMode] = mode.key }
    }
}
