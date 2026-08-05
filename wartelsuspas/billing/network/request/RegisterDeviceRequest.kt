package com.wartelsuspas.billing.network.request

import com.google.gson.annotations.SerializedName

data class RegisterDeviceRequest(

    @SerializedName("device_uuid")
    val deviceUuid: String,

    @SerializedName("device_name")
    val deviceName: String

)