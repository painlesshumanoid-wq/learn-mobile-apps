package com.wartelsuspas.billing.network.response

data class RegisterDeviceResponse(

    val success: Boolean,

    val message: String,

    val device_name: String?

)