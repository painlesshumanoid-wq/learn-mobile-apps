package com.wartelsuspas.billing.service

import com.wartelsuspas.billing.network.response.LatestReleaseResponse
import com.wartelsuspas.billing.network.retrofit.RetrofitClient
import retrofit2.Callback

object OtaService {

    fun latest(
        callback: Callback<LatestReleaseResponse>
    ) {

        RetrofitClient.api
            .latestRelease()
            .enqueue(callback)

    }

}