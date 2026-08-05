package com.wartelsuspas.billing.service

import com.wartelsuspas.billing.manager.SessionManager
import com.wartelsuspas.billing.manager.SessionStatus

object SessionService {

    fun getCurrentSession() =
        SessionManager.getSession()

    fun consumeSecond() {

        val session =
            SessionManager.getSession()
                ?: return

        // Jangan mengurangi waktu jika session sedang pause
        if (session.status != SessionStatus.ACTIVE) {
            return
        }

        session.useSecond()

        if (session.shouldSync()) {
            SyncService.syncNow()
        }
    }

    fun pauseSession() {

        SessionManager
            .getSession()
            ?.pause()

    }

    fun resumeSession() {

        SessionManager
            .getSession()
            ?.resume()

    }

    fun isPaused(): Boolean {

        return SessionManager
            .getSession()
            ?.status == SessionStatus.PAUSED

    }

    fun isExpired(): Boolean {

        return SessionManager
            .getSession()
            ?.isExpired()
            ?: true

    }

    fun finishSession() {

        SessionManager
            .getSession()
            ?.finish()

    }

    fun expireSession() {

        SessionManager
            .getSession()
            ?.expire()

    }

    fun clearSession() {

        SessionManager
            .clearSession()

    }

}