package com.wartelsuspas.billing.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.zxing.integration.android.IntentIntegrator
import com.wartelsuspas.billing.manager.VoucherManager
import com.wartelsuspas.billing.model.Voucher
import com.wartelsuspas.billing.network.response.VoucherStartResponse
import com.wartelsuspas.billing.service.VoucherService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ScanQrActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        startScanner()
    }

    private fun startScanner() {

        val integrator = IntentIntegrator(this)

        integrator.setCaptureActivity(
            CaptureActivityPortrait::class.java
        )

        integrator.setDesiredBarcodeFormats(
            IntentIntegrator.QR_CODE
        )

        integrator.setPrompt("Scan Voucher")

        integrator.setBeepEnabled(true)

        integrator.setOrientationLocked(true)

        integrator.initiateScan()

    }

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {

        val result =
            IntentIntegrator.parseActivityResult(
                requestCode,
                resultCode,
                data
            )

        if (result != null) {

            if (result.contents == null) {

                finish()

                return

            }

            VoucherService.start(

                result.contents.trim(),

                object : Callback<VoucherStartResponse> {

                    override fun onResponse(

                        call: Call<VoucherStartResponse>,

                        response: Response<VoucherStartResponse>

                    ) {

                        if (!response.isSuccessful) {

                            Toast.makeText(

                                this@ScanQrActivity,

                                "Server Error",

                                Toast.LENGTH_LONG

                            ).show()

                            finish()

                            return

                        }

                        val body = response.body() ?: return

                        if (!body.success) {

                            Toast.makeText(

                                this@ScanQrActivity,

                                body.message,

                                Toast.LENGTH_LONG

                            ).show()

                            finish()

                            return

                        }

                        val voucher = body.data ?: return

                        VoucherManager.setVoucher(

                            Voucher(

                                voucher.code,

                                voucher.remaining

                            )

                        )

                        startActivity(

                            Intent(

                                this@ScanQrActivity,

                                VoucherResultActivity::class.java

                            )

                        )

                        finish()

                    }

                    override fun onFailure(

                        call: Call<VoucherStartResponse>,

                        t: Throwable

                    ) {

                        Toast.makeText(

                            this@ScanQrActivity,

                            "Server tidak dapat dihubungi",

                            Toast.LENGTH_LONG

                        ).show()

                        finish()

                    }

                }

            )

        } else {

            super.onActivityResult(

                requestCode,

                resultCode,

                data

            )

        }

    }

}