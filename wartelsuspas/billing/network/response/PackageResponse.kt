package com.wartelsuspas.billing.network.response

data class PackageResponse(

    val success: Boolean,

    val packages: List<String>

)