package com.wartelsuspas.billing.service

import com.wartelsuspas.billing.manager.SessionManager
import com.wartelsuspas.billing.network.request.SyncRequest
import com.wartelsuspas.billing.network.response.SyncResponse
import com.wartelsuspas.billing.network.retrofit.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

object FinishSessionService {

    fun finish(callback: (Boolean) -> Unit) {

        val session = SessionManager.getSession()
            ?: run {
                callback(true)
                return
            }

        val request = SyncRequest(

            sessionId = session.sessionId,

            sessionToken = session.sessionToken,

            deviceUuid = session.deviceUuid,

            sequence = session.syncSequence,

            used = session.usedSinceLastSync,

            remainingLocal = session.remainingLocal

        )

        RetrofitClient.api
            .finishSession(request)
            .enqueue(object : Callback<SyncResponse> {

                override fun onResponse(
                    call: Call<SyncResponse>,
                    response: Response<SyncResponse>
                ) {
                    val body = response.body()
                    callback(response.isSuccessful && body?.status == "SUCCESS")
                }

                override fun onFailure(
                    call: Call<SyncResponse>,
                    t: Throwable
                ) {
                    callback(false)
                }
            })

    }

}