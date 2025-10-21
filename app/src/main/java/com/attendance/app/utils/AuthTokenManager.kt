package com.attendance.app.utils

import android.content.Context
import android.content.SharedPreferences

object AuthTokenManager {
    private const val PREFS_NAME = "attendance_prefs"
    private const val TOKEN_KEY = "auth_token"
    private const val USER_ID_KEY = "user_id"
    private const val USERNAME_KEY = "username"
    private const val EMAIL_KEY = "email"
    private const val FULL_NAME_KEY = "full_name"
    
    private lateinit var prefs: SharedPreferences
    
    fun init(context: Context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }
    
    fun saveToken(token: String) {
        prefs.edit().putString(TOKEN_KEY, token).apply()
    }
    
    fun getToken(): String? {
        return prefs.getString(TOKEN_KEY, null)
    }
    
    fun saveUserInfo(userId: Long, username: String, email: String, fullName: String?) {
        prefs.edit()
            .putLong(USER_ID_KEY, userId)
            .putString(USERNAME_KEY, username)
            .putString(EMAIL_KEY, email)
            .putString(FULL_NAME_KEY, fullName)
            .apply()
    }
    
    fun getUserId(): Long {
        return prefs.getLong(USER_ID_KEY, -1)
    }
    
    fun getUsername(): String? {
        return prefs.getString(USERNAME_KEY, null)
    }
    
    fun getEmail(): String? {
        return prefs.getString(EMAIL_KEY, null)
    }
    
    fun getFullName(): String? {
        return prefs.getString(FULL_NAME_KEY, null)
    }
    
    fun isLoggedIn(): Boolean {
        return getToken() != null && getUserId() != -1L
    }
    
    fun clearAll() {
        prefs.edit().clear().apply()
    }
}