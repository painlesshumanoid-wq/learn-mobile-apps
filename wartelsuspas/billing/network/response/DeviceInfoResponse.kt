package com.wartelsuspas.billing.network.response

import com.google.gson.annotations.SerializedName

data class DeviceInfoResponse(

    val success:Boolean,

    val data:DeviceInfoData?

)

data class DeviceInfoData(

    @SerializedName("device_name")
    val deviceName:String,

    @SerializedName("device_uuid")
    val deviceUuid:String,

    val registered:Boolean,

    val online:Boolean,

    @SerializedName("app_version")
    val appVersion:String,

    @SerializedName("last_seen_at")
    val lastSeenAt:String

)