package com.example.myapplication

import android.content.Context
import androidx.core.content.edit

class UnsafeTokenRepository(context: Context) {

    private val prefs = context.getSharedPreferences("unsafe_prefs", Context.MODE_PRIVATE)

    fun saveToken(token: String) {
        prefs.edit { putString("token", token) }
    }

    fun readToken(): String {
        return prefs.getString("token", null) ?: "Токен не найден"
    }

    fun getPrefsPath(context: Context): String {
        return "${context.applicationInfo.dataDir}/shared_prefs/unsafe_prefs.xml"
    }
}
