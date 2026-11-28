package com.example.myapplication.data.service

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val TOKEN_KEY = stringPreferencesKey("auth_token")
private val USER_FIRST_NAME_KEY = stringPreferencesKey("user_first_name")
private val USER_LAST_NAME_KEY = stringPreferencesKey("user_last_name")
private val USER_EMAIL_KEY = stringPreferencesKey("user_email")

object TokenDataStore{
    private val Context.dataStore by preferencesDataStore("auth_prefs")
    private var appContext: Context? = null

    fun init (context: Context){
        appContext = context.applicationContext
    }

    suspend fun saveToken(token: String){
        appContext?.dataStore?.edit { prefs -> prefs[TOKEN_KEY] = token}
    }

    suspend fun getToken(): String? = appContext?.dataStore?.data?.first()?.get(TOKEN_KEY)

    suspend fun saveUserData(firstName: String, lastName: String, email: String) {
        appContext?.dataStore?.edit { prefs ->
            prefs[USER_FIRST_NAME_KEY] = firstName
            prefs[USER_LAST_NAME_KEY] = lastName
            prefs[USER_EMAIL_KEY] = email
        }
    }

    suspend fun getUserData(): Triple<String, String, String>? {
        val prefs = appContext?.dataStore?.data?.first() ?: return null
        val firstName = prefs[USER_FIRST_NAME_KEY] ?: return null
        val lastName = prefs[USER_LAST_NAME_KEY] ?: ""
        val email = prefs[USER_EMAIL_KEY] ?: ""
        return Triple(firstName, lastName, email)
    }

    suspend fun clear() {
        appContext?.dataStore?.edit { it.clear() }
    }
}