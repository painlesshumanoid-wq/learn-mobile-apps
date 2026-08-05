package com.wartelsuspas.billing.service

import android.util.Log
import com.wartelsuspas.billing.BuildConfig
import com.wartelsuspas.billing.manager.PrefManager
import com.wartelsuspas.billing.network.request.HeartbeatRequest
import com.wartelsuspas.billing.network.response.HeartbeatResponse
import com.wartelsuspas.billing.network.retrofit.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

object HeartbeatService {

    fun send(pref: PrefManager) {
        RetrofitClient.api.heartbeat(
            HeartbeatRequest(
                pref.getDeviceUuid(),
                BuildConfig.VERSION_NAME
            )
        ).enqueue(object : Callback<HeartbeatResponse>{
            override fun onResponse(
                call: Call<HeartbeatResponse>,
                response: Response<HeartbeatResponse>
            ) {
                Log.d(
                    "HEARTBEAT",
                    "HTTP=${response.code()}"
                )
            }

            override fun onFailure(
                call: Call<HeartbeatResponse>,
                t: Throwable
            ) {
                Log.e(
                    "HEARTBEAT",
                    t.message ?: ""
                )
            }
        })
    }
}