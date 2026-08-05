package com.wartelsuspas.billing.activity

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.wartelsuspas.billing.databinding.ActivityDeviceInfoBinding
import com.wartelsuspas.billing.manager.PrefManager
import com.wartelsuspas.billing.network.response.DeviceInfoResponse
import com.wartelsuspas.billing.service.DeviceInfoService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DeviceInfoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDeviceInfoBinding

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        binding =
            ActivityDeviceInfoBinding.inflate(layoutInflater)

        setContentView(binding.root)

        loadDevice()

    }

    private fun loadDevice() {

        DeviceInfoService.get(

            PrefManager(this),

            object : Callback<DeviceInfoResponse> {

                override fun onResponse(

                    call: Call<DeviceInfoResponse>,

                    response: Response<DeviceInfoResponse>

                ) {

                    if (!response.isSuccessful)
                        return

                    val data =
                        response.body()?.data
                            ?: return

                    binding.txtDeviceName.text =
                        data.deviceName

                    binding.txtUuid.text =
                        data.deviceUuid

                    binding.txtVersion.text =
                        data.appVersion

                    binding.txtLastSeen.text =
                        data.lastSeenAt

                    binding.txtStatus.text =
                        if (data.online)
                            "ONLINE"
                        else
                            "OFFLINE"

                }

                override fun onFailure(

                    call: Call<DeviceInfoResponse>,

                    t: Throwable

                ) {

                    Toast.makeText(

                        this@DeviceInfoActivity,

                        t.message,

                        Toast.LENGTH_LONG

                    ).show()

                }

            }

        )

    }

}