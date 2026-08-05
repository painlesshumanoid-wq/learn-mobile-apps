package com.wartelsuspas.billing.service

import com.wartelsuspas.billing.network.request.RegisterDeviceRequest
import com.wartelsuspas.billing.network.response.RegisterDeviceResponse
import com.wartelsuspas.billing.network.retrofit.RetrofitClient
import retrofit2.Call
import retrofit2.Callback

object RegisterDeviceService {

    fun register(

        deviceUuid:String,

        deviceName:String,

        callback:Callback<RegisterDeviceResponse>

    ){

        RetrofitClient.api.registerDevice(

            RegisterDeviceRequest(

                deviceUuid,

                deviceName

            )

        ).enqueue(callback)

    }

}