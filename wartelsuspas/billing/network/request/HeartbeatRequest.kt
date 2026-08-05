package com.wartelsuspas.billing.network.request

import com.google.gson.annotations.SerializedName

data class HeartbeatRequest(

    @SerializedName("device_uuid")
    val deviceUuid:String,

    @SerializedName("app_version")
    val appVersion:String

)