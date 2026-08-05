package com.wartelsuspas.billing.network.response

import com.google.gson.annotations.SerializedName

data class StartSessionData(

    @SerializedName("session_id")
    val sessionId: String,

    @SerializedName("session_token")
    val sessionToken: String,

    @SerializedName("voucher_code")
    val voucherCode: String,

    @SerializedName("remaining")
    val remaining: Int,

    @SerializedName("sync_sequence")
    val syncSequence: Int

)