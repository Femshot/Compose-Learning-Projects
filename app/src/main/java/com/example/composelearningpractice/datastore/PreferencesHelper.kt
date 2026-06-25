package com.example.composelearningpractice.datastore

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map


const val PREFERENCES = "preferences"

private val Context.preferenceStore by preferencesDataStore(name = PREFERENCES)

class PreferencesHelper(private val context: Context) {

    companion object {
        val DARK_MODE = booleanPreferencesKey("dark_mode")
        val MESSAGE = stringPreferencesKey("message")
    }

    suspend fun setDarkMode(dorkModeOn: Boolean) {
        context.preferenceStore.edit { preferences ->
            preferences[DARK_MODE] = dorkModeOn
        }
    }

    val isDarkMode = context.preferenceStore.data.map { preferences ->
        preferences[DARK_MODE] ?: false
    }

    suspend fun setMessage(message: String) {
        context.preferenceStore.edit { preferences ->
            preferences[MESSAGE] = message
        }
    }

    suspend fun getMessage(): String {
        val pref = context.preferenceStore.data.first()
        return pref[MESSAGE] ?: "No message"
    }
}
