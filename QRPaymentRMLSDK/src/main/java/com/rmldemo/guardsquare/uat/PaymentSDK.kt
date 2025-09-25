package com.rmldemo.guardsquare.uat

import android.app.Activity
import android.content.Context
import android.content.Intent

/**
 * Public entry point SDK.
 * Usage:
 *   PaymentSDK.init(context, config)
 *   PaymentSDK.startScan(activity, callback)
 */
object PaymentSDK {
    private var initialized = false
    private lateinit var cfg: SDKConfig

    fun init(context: Context, config: SDKConfig = SDKConfig.default(context)) {
        cfg = config
        PaymentStorage.init(context)
        PaymentLogger.i("PaymentSDK initialized")
        initialized = true
    }

    /**
     * Start scan flow. The result will be delivered to callback.
     * We start SDK Activity for result.
     */
    fun startScan(activity: Activity, requestCode: Int, callback: PaymentCallback? = null) {
        if (!initialized) {
            init(activity.applicationContext)
        }

        // register callback in storage so ScanActivity can fetch it
        PaymentCallbackRegistry.register(callback)

        val intent = Intent(activity, ScanActivity::class.java)
        activity.startActivityForResult(intent, requestCode)
    }
}