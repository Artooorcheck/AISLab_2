package com.example.myapplication
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec
import android.util.Base64

class CryptoManager {

    private val keyAlias = "token_key_alias"
    private val transformation = "AES/GCM/NoPadding"

    private fun getKeyStore(): KeyStore {
        return KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
    }

    fun createKeyIfNeeded() {
        val keyStore = getKeyStore()
        if (keyStore.containsAlias(keyAlias)) return

        val keyGenerator = KeyGenerator.getInstance(
            KeyProperties.KEY_ALGORITHM_AES,
            "AndroidKeyStore"
        )

        val spec = KeyGenParameterSpec.Builder(
            keyAlias,
            KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
        )
            .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
            .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
            .setKeySize(256)
            .build()

        keyGenerator.init(spec)
        keyGenerator.generateKey()
    }

    private fun getSecretKey(): SecretKey {
        val keyStore = getKeyStore()
        return keyStore.getKey(keyAlias, null) as SecretKey
    }

    fun encrypt(data: String): Pair<String, String> {
        val cipher = Cipher.getInstance(transformation)
        cipher.init(Cipher.ENCRYPT_MODE, getSecretKey())

        val iv = Base64.encodeToString(cipher.iv, Base64.DEFAULT)
        val encrypted = Base64.encodeToString(
            cipher.doFinal(data.toByteArray(Charsets.UTF_8)),
            Base64.DEFAULT
        )

        return iv to encrypted
    }

    fun decrypt(ivBase64: String, encryptedBase64: String): String {
        val cipher = Cipher.getInstance(transformation)
        val spec = GCMParameterSpec(128, Base64.decode(ivBase64, Base64.DEFAULT))

        cipher.init(Cipher.DECRYPT_MODE, getSecretKey(), spec)

        val decrypted = cipher.doFinal(Base64.decode(encryptedBase64, Base64.DEFAULT))
        return String(decrypted, Charsets.UTF_8)
    }
}