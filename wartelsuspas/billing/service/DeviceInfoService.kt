package com.wartelsuspas.billing.service

import com.wartelsuspas.billing.manager.PrefManager
import com.wartelsuspas.billing.network.request.DeviceInfoRequest
import com.wartelsuspas.billing.network.response.DeviceInfoResponse
import com.wartelsuspas.billing.network.retrofit.RetrofitClient
import retrofit2.Call
import retrofit2.Callback

object DeviceInfoService {

    fun get(

        pref:PrefManager,

        callback:Callback<DeviceInfoResponse>

    ){

        RetrofitClient.api.deviceInfo(

            DeviceInfoRequest(

                pref.getDeviceUuid()

            )

        ).enqueue(callback)

    }

}