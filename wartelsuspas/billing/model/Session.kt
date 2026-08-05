package com.wartelsuspas.billing.model

import com.wartelsuspas.billing.manager.SessionStatus

data class Session(

    val sessionId: String,

    val sessionToken: String,

    val deviceUuid: String,

    val voucherCode: String,

    var remainingLocal: Int,

    // Nomor transaksi sinkronisasi
    var syncSequence: Int,

    // Total detik yang belum berhasil disinkronkan ke server
    var usedSinceLastSync: Int,

    var status: SessionStatus

) {

    /**
     * Dipanggil setiap 1 detik.
     */
    fun useSecond() {

        if (status != SessionStatus.ACTIVE) {
            return
        }

        if (remainingLocal > 0) {

            remainingLocal--

            usedSinceLastSync++

        }

    }

    /**
     * Dipanggil setelah server mengembalikan status OK.
     */
    fun increaseSyncSequence() {

        syncSequence++

    }

    /**
     * Dipanggil setelah sinkronisasi berhasil.
     */
    fun resetPendingUsage() {

        usedSinceLastSync = 0

    }

    /**
     * Sinkronisasi dilakukan setiap 30 detik.
     */
    fun shouldSync(): Boolean {

        return usedSinceLastSync >= 30

    }

    fun finish() {

        status = SessionStatus.FINISHED

    }

    fun expire() {

        status = SessionStatus.EXPIRED

    }

    fun isExpired(): Boolean {

        return remainingLocal <= 0

    }

    fun getRemainingMinute(): Int {

        return remainingLocal / 60

    }

    fun getRemainingSecond(): Int {

        return remainingLocal % 60

    }

    fun getFormattedTime(): String {

        val minute = remainingLocal / 60
        val second = remainingLocal % 60

        return String.format("%02d:%02d", minute, second)

    }

    fun consumePendingUsage(second: Int) {
        usedSinceLastSync -= second
        if (usedSinceLastSync < 0) {
            usedSinceLastSync = 0
        }
    }

    fun getPendingUsage(): Int {
        return usedSinceLastSync
    }

    fun pause() {

        status = SessionStatus.PAUSED

    }

    fun resume() {

        status = SessionStatus.ACTIVE

    }
}