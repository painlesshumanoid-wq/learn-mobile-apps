package com.wartelsuspas.billing.network.response

import com.google.gson.annotations.SerializedName

data class SyncResponse(

    val status: String,

    val message: String,

    val remaining: Int?,

    @SerializedName("used")
    val used: Int?,

    @SerializedName("last_sequence")
    val lastSequence: Int?,

    @SerializedName("session_status")
    val sessionStatus: String?,

    @SerializedName("server_time")
    val serverTime: String?

)