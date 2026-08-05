package com.wartelsuspas.billing.manager

import com.wartelsuspas.billing.model.Session

object SessionManager {

    private var currentSession: Session? = null

    fun getSession(): Session? {
        return currentSession
    }

    fun clearSession() {
        currentSession = null
    }

    fun createSession(
        sessionId: String,
        sessionToken: String,
        voucherCode: String,
        remaining: Int,
        syncSequence: Int,
        deviceUuid: String
    ) {

        currentSession = Session(

            sessionId = sessionId,

            sessionToken = sessionToken,

            deviceUuid = deviceUuid,

            voucherCode = voucherCode,

            remainingLocal = remaining,

            syncSequence = syncSequence,

            usedSinceLastSync = 0,

            status = SessionStatus.ACTIVE

        )

    }

}