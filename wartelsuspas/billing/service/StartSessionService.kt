package com.wartelsuspas.billing.service

import com.wartelsuspas.billing.network.request.StartSessionRequest
import com.wartelsuspas.billing.network.response.StartSessionResponse
import com.wartelsuspas.billing.network.retrofit.RetrofitClient
import retrofit2.Callback

object StartSessionService {

    fun start(

        voucherCode: String,

        deviceUuid: String,

        callback: Callback<StartSessionResponse>

    ) {

        val request = StartSessionRequest(

            voucherCode = voucherCode,

            deviceUuid = deviceUuid

        )

        RetrofitClient.api
            .startSession(request)
            .enqueue(callback)

    }

}