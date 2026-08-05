package com.wartelsuspas.billing.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.wartelsuspas.billing.manager.VoucherManager
import com.wartelsuspas.billing.model.Voucher
import com.wartelsuspas.billing.service.StartSessionService
import com.wartelsuspas.billing.manager.PrefManager
import com.wartelsuspas.billing.manager.SessionManager
import com.wartelsuspas.billing.manager.WhatsappManager
import com.wartelsuspas.billing.network.response.StartSessionResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import com.google.gson.Gson
import com.wartelsuspas.billing.R
import com.wartelsuspas.billing.network.response.StartSessionErrorResponse

class VoucherResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_voucher_result)

        val txtVoucher =
            findViewById<TextView>(R.id.txtVoucher)

        val btnMulaiSesi =
            findViewById<Button>(R.id.btnMulaiSesi)

        val voucher = VoucherManager.getVoucher()

        if (voucher == null) {

            txtVoucher.text = "Voucher tidak ditemukan"

            finish()

            return

        }

        txtVoucher.text =
            "Voucher : ${voucher.code}\n\nDurasi : ${voucher.remaining} detik"

        btnMulaiSesi.setOnClickListener {

            val voucher = VoucherManager.getVoucher()?: return@setOnClickListener
            val prefManager = PrefManager(this)
            val deviceUuid = prefManager.getDeviceUuid()

            StartSessionService.start(

                voucher.code,
                deviceUuid,

                object : Callback<StartSessionResponse> {

                    override fun onResponse(
                        call: Call<StartSessionResponse>,
                        response: Response<StartSessionResponse>
                    ) {

                        if (!response.isSuccessful) {
                            val error = try {
                                Gson().fromJson(
                                    response.errorBody()?.charStream(),
                                    StartSessionErrorResponse::class.java
                                )
                            } catch (e: Exception) {
                                null
                            }

                            Toast.makeText(
                                this@VoucherResultActivity,
                                error?.message ?: "HTTP ${response.code()}",
                                Toast.LENGTH_LONG
                            ).show()
                            return
                        }

                        val body = response.body()

                        if (body == null) {
                            Toast.makeText(
                                this@VoucherResultActivity,
                                "Response server kosong",
                                Toast.LENGTH_LONG
                            ).show()
                            return
                        }

                        if (!body.success) {
                            Toast.makeText(
                                this@VoucherResultActivity,
                                body.message,
                                Toast.LENGTH_LONG
                            ).show()
                            return
                        }

                        val data = body.data ?: run {
                            Toast.makeText(
                                this@VoucherResultActivity,
                                "Data session tidak valid",
                                Toast.LENGTH_LONG
                            ).show()
                            return
                        }

                        // Safety check
                        if (data.remaining <= 0) {
                            Toast.makeText(
                                this@VoucherResultActivity,
                                "Saldo voucher habis",
                                Toast.LENGTH_LONG
                            ).show()
                            return
                        }

                        SessionManager.createSession(

                            sessionId = data.sessionId,

                            sessionToken = data.sessionToken,

                            voucherCode = data.voucherCode,

                            remaining = data.remaining,

                            syncSequence = data.syncSequence,

                            deviceUuid = deviceUuid

                        )

                        startActivity(
                            Intent(
                                this@VoucherResultActivity,
                                SessionActivity::class.java
                            )
                        )

                        WhatsappManager.open(this@VoucherResultActivity)

                        finish()

                    }

                    override fun onFailure(
                        call: Call<StartSessionResponse>,
                        t: Throwable
                    ) {
                        Toast.makeText(
                            this@VoucherResultActivity,
                            t.message,
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            )
        }
    }
}