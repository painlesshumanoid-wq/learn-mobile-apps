package com.wartelsuspas.billing.service

import android.util.Log
import com.wartelsuspas.billing.manager.SessionManager
import com.wartelsuspas.billing.manager.SessionStatus
import com.wartelsuspas.billing.network.request.SyncRequest
import com.wartelsuspas.billing.network.response.SyncResponse
import com.wartelsuspas.billing.network.retrofit.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

object SyncService {

    private var syncing = false

    private var terminatedListener: (() -> Unit)? = null
    private var networkLostListener: (() -> Unit)? = null
    private var networkRestoredListener: (() -> Unit)? = null

    fun setOnTerminatedListener(listener: (() -> Unit)?) {
        terminatedListener = listener
    }

    fun setOnNetworkLostListener(listener: (() -> Unit)?) {
        networkLostListener = listener
    }

    fun setOnNetworkRestoredListener(listener: (() -> Unit)?) {
        networkRestoredListener = listener
    }

    fun syncNow() {

        if (syncing) {
            return
        }

        val session = SessionManager.getSession() ?: return

        if (session.status != SessionStatus.ACTIVE) {
            return
        }

        if (session.getPendingUsage() <= 0) {
            return
        }

        syncing = true

        val used = minOf(
            30,
            session.getPendingUsage()
        )

        val request = SyncRequest(

            sessionId = session.sessionId,

            sessionToken = session.sessionToken,

            deviceUuid = session.deviceUuid,

            sequence = session.syncSequence,

            used = used,

            remainingLocal = session.remainingLocal

        )

        Log.d("SYNC", "REQUEST : $request")

        RetrofitClient.api
            .sync(request)
            .enqueue(object : Callback<SyncResponse> {

                override fun onResponse(

                    call: Call<SyncResponse>,

                    response: Response<SyncResponse>

                ) {

                    syncing = false

                    if (!response.isSuccessful) {

                        Log.e(
                            "SYNC",
                            "HTTP ${response.code()}"
                        )

                        return

                    }

                    networkRestoredListener?.invoke()

                    val body = response.body() ?: return

                    Log.d(
                        "SYNC",
                        "RESPONSE : $body"
                    )

                    handleResponse(body)

                }

                override fun onFailure(

                    call: Call<SyncResponse>,

                    t: Throwable

                ) {

                    syncing = false

                    Log.e(
                        "SYNC",
                        "NETWORK ERROR",
                        t
                    )

                    networkLostListener?.invoke()

                }

            })

    }

    private fun handleResponse(
        response: SyncResponse
    ) {

        when (response.status) {

            "SUCCESS" ->
                onSuccess(response)

            "DUPLICATE" ->
                onDuplicate()

            "TERMINATED" ->
                onTerminated()

            "INVALID_SEQUENCE" ->
                onInvalidSequence()

            "INVALID_USED" ->
                onInvalidUsed()

            else ->
                onFailed()

        }

    }

    private fun onSuccess(
        response: SyncResponse
    ) {

        val session =
            SessionManager.getSession()
                ?: return

        val used =
            response.used ?: 0

        session.remainingLocal =
            response.remaining ?: session.remainingLocal

        session.consumePendingUsage(
            used
        )

        session.syncSequence =
            (response.lastSequence ?: session.syncSequence) + 1

        Log.d(
            "SYNC",
            "SUCCESS -> remaining=${session.remainingLocal}, nextSequence=${session.syncSequence}"
        )

        // Offline retry otomatis
        if (
            session.status == SessionStatus.ACTIVE &&
            session.shouldSync()
        ) {
            syncNow()
        }

    }

    private fun onDuplicate() {

        val session =
            SessionManager.getSession()
                ?: return

        session.syncSequence++

        session.consumePendingUsage(
            minOf(
                30,
                session.getPendingUsage()
            )
        )

        Log.d(
            "SYNC",
            "DUPLICATE"
        )

        if (
            session.status == SessionStatus.ACTIVE &&
            session.shouldSync()
        ) {
            syncNow()
        }

    }

    private fun onTerminated() {

        Log.d(
            "SYNC",
            "TERMINATED"
        )

        SessionService.finishSession()

        SessionService.clearSession()

        terminatedListener?.invoke()

    }

    private fun onInvalidSequence() {

        Log.e(
            "SYNC",
            "INVALID SEQUENCE"
        )

    }

    private fun onInvalidUsed() {

        Log.e(
            "SYNC",
            "INVALID USED"
        )

    }

    private fun onFailed() {

        Log.e(
            "SYNC",
            "FAILED"
        )

    }

}