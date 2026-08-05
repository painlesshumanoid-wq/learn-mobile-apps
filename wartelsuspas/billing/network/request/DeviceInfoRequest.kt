package com.wartelsuspas.billing.network.request

import com.google.gson.annotations.SerializedName

data class DeviceInfoRequest(

    @SerializedName("device_uuid")
    val deviceUuid:String

)