package com.wartelsuspas.billing.network.response

data class VoucherStartResponse(

    val success:Boolean,

    val message:String?,

    val data:VoucherData?

)

data class VoucherData(

    val code:String,

    val remaining:Int,

    val status:String

)