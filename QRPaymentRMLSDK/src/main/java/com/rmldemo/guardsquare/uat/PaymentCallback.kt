package com.rmldemo.guardsquare.uat

/**
 * Callback interface untuk dikirim ke aplikasi pemanggil.
 */
interface PaymentCallback {
    /**
     * Dipanggil saat QR terbaca (belum melakukan pembayaran).
     * - nominal: Long? (null bila tidak tersedia)
     * - raw: isi payload QR
     */
    fun onQrScanned(nominal: Long?, raw: String)

    /**
     * Dipanggil saat user melakukan aksi bayar (di SDK).
     */
    fun onPaymentRequested(nominal: Long?, raw: String)

    /**
     * Error handling
     */
    fun onError(throwable: Throwable)
}