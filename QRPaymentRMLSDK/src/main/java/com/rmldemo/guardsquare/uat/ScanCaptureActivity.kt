package com.rmldemo.guardsquare.uat

import com.journeyapps.barcodescanner.CaptureActivity

/**
 * Activity kosong yang mewarisi bawaan ZXing CaptureActivity.
 * Tujuannya agar tetap bisa diakses dari SDK dan digunakan sebagai activity scanner.
 */
class ScanCaptureActivity : CaptureActivity()