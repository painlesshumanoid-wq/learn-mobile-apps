package com.wartelsuspas.billing.service

import com.wartelsuspas.billing.network.request.VoucherStartRequest
import com.wartelsuspas.billing.network.response.VoucherStartResponse
import com.wartelsuspas.billing.network.retrofit.RetrofitClient

import retrofit2.Call
import retrofit2.Callback

object VoucherService {

    fun start(

        code:String,

        callback:Callback<VoucherStartResponse>

    ){

        RetrofitClient.api

            .startVoucher(

                VoucherStartRequest(code)

            )

            .enqueue(callback)

    }

}