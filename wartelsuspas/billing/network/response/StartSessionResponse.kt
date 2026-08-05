package com.wartelsuspas.billing.network.response

data class StartSessionResponse(

    val success: Boolean,

    val message: String,

    val data: StartSessionData?

)