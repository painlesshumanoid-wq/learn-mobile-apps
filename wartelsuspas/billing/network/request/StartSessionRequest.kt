package com.wartelsuspas.billing.network.request

import com.google.gson.annotations.SerializedName

data class StartSessionRequest(

    @SerializedName("voucher_code")
    val voucherCode: String,

    @SerializedName("device_uuid")
    val deviceUuid: String

)