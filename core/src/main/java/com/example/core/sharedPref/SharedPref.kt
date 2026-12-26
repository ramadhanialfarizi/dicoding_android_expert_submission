package com.example.core.sharedPref

import android.content.Context
import android.os.Build
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import androidx.core.content.edit
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import com.example.core.BuildConfig
import com.example.core.Constant
import com.securepreferences.SecurePreferences

class SharedPref(context: Context) {
    companion object {
        private const val PREF_NAME = Constant.PREF_NAME
        private const val THEME_KEY = Constant.THEME_KEY

        private const val BUY_STATUS_KEY = Constant.BUY_STATUS_KEY
    }

//    private val preference = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    private val preference = if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
        val spec = KeyGenParameterSpec.Builder(
            MasterKey.DEFAULT_MASTER_KEY_ALIAS,
            KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
        ).setBlockModes(KeyProperties.BLOCK_MODE_GCM)
            .setKeySize(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE)
            .setEncryptionPaddings(
                KeyProperties.ENCRYPTION_PADDING_NONE)
            .build()

        val masterKey = MasterKey.Builder(context)
            .setKeyGenParameterSpec(spec)
            .build()

        EncryptedSharedPreferences.create(
            context,
            PREF_NAME,
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    } else {
        SecurePreferences(context, BuildConfig.SECURE_PREF_KEY, PREF_NAME)
    }

    fun setDarkTheme(status: Boolean) {
        preference.edit { putBoolean(THEME_KEY, status) }
    }

    fun getDarkTheme(): Boolean {
        return preference.getBoolean(THEME_KEY, false)
    }

    fun setBuyStatus(status: Boolean) {
        preference.edit { putBoolean(BUY_STATUS_KEY, status) }
    }

    fun getBuyStatus(): Boolean {
        return preference.getBoolean(BUY_STATUS_KEY, false)
    }
}