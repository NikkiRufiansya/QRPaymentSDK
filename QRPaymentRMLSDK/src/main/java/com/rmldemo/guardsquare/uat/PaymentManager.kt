package com.rmldemo.guardsquare.uat

import android.content.Context
import android.widget.Toast

/**
 * Manager sederhana untuk handle aksi "Bayar".
 * Di implementasi nyata, ini akan panggil backend, handle token, dsb.
 */
class PaymentManager(private val context: Context) {

    fun processPayment(nominal: Long?, raw: String?, onComplete: (success: Boolean, message: String) -> Unit) {
        // Stub: simulasi processing
        Toast.makeText(context, "Memproses pembayaran Rp ${nominal ?: 0}", Toast.LENGTH_SHORT).show()
        // Simulate success after short delay (synchronous here for simplicity)
        onComplete(true, "OK")
    }
}