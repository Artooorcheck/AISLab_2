package com.example.myapplication

import android.content.Context
import androidx.core.content.edit

class SecureTokenRepository(context: Context) {

    private val prefs = context.getSharedPreferences("secure_prefs", Context.MODE_PRIVATE)
    private val cryptoManager = CryptoManager()

    init {
        cryptoManager.createKeyIfNeeded()
    }

    fun saveToken(token: String) {
        val (iv, encrypted) = cryptoManager.encrypt(token)
        prefs.edit {
            putString("token_iv", iv)
                .putString("token_encrypted", encrypted)
        }
    }

    fun readToken(): String {
        val iv = prefs.getString("token_iv", null) ?: return "IV не найден"
        val encrypted = prefs.getString("token_encrypted", null) ?: return "Шифртекст не найден"
        return cryptoManager.decrypt(iv, encrypted)
    }

    fun readEncryptedRaw(): String {
        return prefs.getString("token_encrypted", null) ?: "Нет зашифрованного токена"
    }

    fun getPrefsPath(context: Context): String {
        return "${context.applicationInfo.dataDir}/shared_prefs/secure_prefs.xml"
    }
}
