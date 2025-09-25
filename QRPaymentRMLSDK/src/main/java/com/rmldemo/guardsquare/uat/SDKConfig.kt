package com.rmldemo.guardsquare.uat

import android.content.Context
import android.graphics.Color

data class SDKConfig(
    val merchantName: String? = null,
    val themePrimaryColor: Int = Color.parseColor("#0B7AFE"),
    val autoBeep: Boolean = true
) {
    companion object {
        fun default(context: Context): SDKConfig {
            return SDKConfig(merchantName = null)
        }
    }
}