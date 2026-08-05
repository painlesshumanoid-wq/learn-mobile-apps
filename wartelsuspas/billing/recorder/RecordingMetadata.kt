package com.wartelsuspas.billing.recorder

data class RecordingMetadata(

    val sessionId: String,

    val deviceUuid: String,

    val voucherCode: String,

    val startedAt: Long,

    var finishedAt: Long = 0L,

    var duration: Long = 0L,

    var micFile: String = "",

    var internalFile: String = "",

    var mixedFile: String = "",
    var uploaded:Boolean=false
)