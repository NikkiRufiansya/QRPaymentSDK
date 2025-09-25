package com.rmldemo.guardsquare.uat

object PaymentCallbackRegistry {
    // single callback (library simple). For multi-consumer, gunakan Map dengan id.
    private var callback: PaymentCallback? = null

    fun register(cb: PaymentCallback?) {
        callback = cb
    }

    fun fetch(): PaymentCallback? {
        return callback
    }

    fun clear() {
        callback = null
    }
}