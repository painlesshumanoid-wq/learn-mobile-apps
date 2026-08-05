package com.wartelsuspas.billing.network.request

import com.google.gson.annotations.SerializedName

data class SyncRequest(

    @SerializedName("session_id")
    val sessionId: String,

    @SerializedName("session_token")
    val sessionToken: String,

    @SerializedName("device_uuid")
    val deviceUuid: String,

    val sequence: Int,

    val used: Int,

    @SerializedName("remaining_local")
    val remainingLocal: Int

)