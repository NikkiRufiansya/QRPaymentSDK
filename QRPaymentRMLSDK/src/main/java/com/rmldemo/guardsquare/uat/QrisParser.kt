package com.rmldemo.guardsquare.uat

/**
 * Sederhana: coba parse TLV style QRIS; kalau tidak cocok, fallback mencari "amount=12345"
 *
 * Note: Ini bukan implementasi QRIS lengkap. Untuk produksi, pakai spesifikasi QRIS TLV lengkap.
 */
object QrisParser {

    /**
     * Cari nominal (in cents or rupiah depending payload).
     * Return null jika tidak ditemukan.
     */
    fun parseAmount(raw: String): Long? {
        // 1) quick regex fallback: amount=12345 or AMOUNT:12345
        val regex = "(?i)(?:amount[:=])(\\d+)".toRegex()
        regex.find(raw)?.let {
            return it.groupValues[1].toLongOrNull()
        }

        // 2) TLV simple: tag(2)len(2)value... look for tag "54" or "54" often for merchant amount? (example)
        try {
            var i = 0
            while (i + 4 <= raw.length) {
                val tag = raw.substring(i, i + 2)
                val len = raw.substring(i + 2, i + 4).toIntOrNull() ?: break
                i += 4
                if (i + len > raw.length) break
                val value = raw.substring(i, i + len)
                // contoh: tag "54" atau "54" bukan standar—sesuaikan bila punya spec
                if (tag == "54" || tag.equals("54", true)) {
                    return value.toLongOrNull()
                }
                i += len
            }
        } catch (t: Throwable) {
            PaymentLogger.e("TLV parse error", t)
        }
        return null
    }
}