package com.wartelsuspas.billing.activity

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.wartelsuspas.billing.databinding.ActivityRegisterDeviceBinding
import com.wartelsuspas.billing.manager.PrefManager
import com.wartelsuspas.billing.network.response.RegisterDeviceResponse
import com.wartelsuspas.billing.service.RegisterDeviceService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RegisterDeviceActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterDeviceBinding

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        binding = ActivityRegisterDeviceBinding.inflate(layoutInflater)

        setContentView(binding.root)

        binding.btnRegister.setOnClickListener {

            val deviceName =
                binding.edtDeviceName.text.toString().trim()

            if (deviceName.isEmpty()) {

                binding.edtDeviceName.error =
                    "Nama device wajib diisi"

                return@setOnClickListener

            }

            val deviceUuid = PrefManager(this).getDeviceUuid()

            binding.txtDeviceUuid.text = deviceUuid

            RegisterDeviceService.register(

                deviceUuid,

                deviceName,

                object : Callback<RegisterDeviceResponse> {

                    override fun onResponse(
                        call: Call<RegisterDeviceResponse>,
                        response: Response<RegisterDeviceResponse>
                    ) {

                        if (response.isSuccessful && response.body()?.success == true) {

                            Toast.makeText(
                                this@RegisterDeviceActivity,
                                response.body()!!.message,
                                Toast.LENGTH_LONG
                            ).show()

                            PrefManager(this@RegisterDeviceActivity)
                                .saveDeviceName(deviceName)

                            finish()

                        } else {

                            Toast.makeText(
                                this@RegisterDeviceActivity,
                                "HTTP=${response.code()}",
                                Toast.LENGTH_LONG
                            ).show()

                        }

                    }

                    override fun onFailure(
                        call: Call<RegisterDeviceResponse>,
                        t: Throwable
                    ) {

                        Toast.makeText(
                            this@RegisterDeviceActivity,
                            t.message,
                            Toast.LENGTH_LONG
                        ).show()

                    }

                }

            )

        }

    }

}