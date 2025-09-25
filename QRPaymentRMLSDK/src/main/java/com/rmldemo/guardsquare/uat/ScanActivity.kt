package com.rmldemo.guardsquare.uat

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.appcompat.app.AppCompatActivity
import com.journeyapps.barcodescanner.CaptureActivity
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanOptions

class ScanActivity : AppCompatActivity() {

    private lateinit var resultText: TextView
    private lateinit var payButton: Button
    private var nominal: Long? = null
    private var rawQr: String? = null

    private lateinit var barcodeLauncher: ActivityResultLauncher<ScanOptions>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_scan)

        // bind view
        resultText = findViewById(R.id.txtResult)
        payButton = findViewById(R.id.btnPay)
        payButton.isEnabled = false
        payButton.visibility = View.GONE

        // inisialisasi barcodeLauncher di onCreate (bukan di property constructor)
        barcodeLauncher = registerForActivityResult(ScanContract()) { result ->
            handleScanResult(result)
        }

        startScan()

        payButton.setOnClickListener {
            doPayment()
        }
    }

    private fun startScan() {
        val options = ScanOptions().apply {
            setPrompt("Scan QR Anda")
            setBeepEnabled(true)
            setOrientationLocked(true)
            setCaptureActivity(CaptureActivity::class.java)
        }
        barcodeLauncher.launch(options)
    }

    private fun handleScanResult(result: com.journeyapps.barcodescanner.ScanIntentResult) {
        if (result.contents != null) {
            rawQr = result.contents
            nominal = QrisParser.parseAmount(result.contents)

            // simpan terakhir
            rawQr?.let { PaymentStorage.saveLast(it) }

            // tampil UI
            resultText.text = "Nominal: Rp ${nominal ?: 0}"
            payButton.isEnabled = true
            payButton.visibility = View.VISIBLE

            // show toast (callback internal)
            Toast.makeText(this, "QR Scan berhasil:\n$rawQr", Toast.LENGTH_LONG).show()

            // kirim hasil ke callback registered (jika ada)
            try {
                PaymentCallbackRegistry.fetch()?.onQrScanned(nominal, rawQr ?: "")
            } catch (t: Throwable) {
                PaymentLogger.e("callback onQrScanned failed", t)
            }
        } else {
            resultText.text = "Scan dibatalkan"
            Toast.makeText(this, "Scan dibatalkan", Toast.LENGTH_SHORT).show()
        }
    }

    private fun doPayment() {
        val manager = PaymentManager(this)
        manager.processPayment(nominal, rawQr) { success, msg ->
            if (success) {
                Toast.makeText(this, "Pembayaran berhasil", Toast.LENGTH_SHORT).show()

                try {
                    PaymentCallbackRegistry.fetch()?.onPaymentRequested(nominal, rawQr ?: "")
                } catch (t: Throwable) {
                    PaymentLogger.e("callback onPaymentRequested failed", t)
                }

                val intent = Intent().apply {
                    putExtra("nominal", nominal)
                    putExtra("rawQR", rawQr)
                }
                setResult(Activity.RESULT_OK, intent)
                PaymentCallbackRegistry.clear()
                finish()
            } else {
                Toast.makeText(this, "Pembayaran gagal: $msg", Toast.LENGTH_LONG).show()
            }
        }
    }
}