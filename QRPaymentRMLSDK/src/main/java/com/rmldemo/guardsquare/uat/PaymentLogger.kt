package com.rmldemo.guardsquare.uat

import android.util.Log

internal object PaymentLogger {
    private const val TAG = "GuardSDK"

    fun i(msg: String) = Log.i(TAG, msg)
    fun d(msg: String) = Log.d(TAG, msg)
    fun e(msg: String, t: Throwable? = null) = Log.e(TAG, msg, t)
}