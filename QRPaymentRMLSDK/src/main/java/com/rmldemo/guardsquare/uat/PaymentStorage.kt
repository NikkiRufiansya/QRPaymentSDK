package com.rmldemo.guardsquare.uat

import android.content.Context
import android.content.SharedPreferences

internal object PaymentStorage {
    private const val PREF = "com_rmldemo_guardsquare_uat_prefs"
    private const val KEY_LAST_QR = "last_qr"
    private lateinit var prefs: SharedPreferences

    fun init(context: Context) {
        prefs = context.getSharedPreferences(PREF, Context.MODE_PRIVATE)
    }

    fun saveLast(qr: String) {
        prefs.edit().putString(KEY_LAST_QR, qr).apply()
    }

    fun getLast(): String? = prefs.getString(KEY_LAST_QR, null)
}