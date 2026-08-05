package com.wartelsuspas.billing.service

import com.wartelsuspas.billing.network.response.PackageResponse
import com.wartelsuspas.billing.network.retrofit.RetrofitClient
import retrofit2.Call
import retrofit2.Callback

object PackageService {

    fun getPackages(

        callback: Callback<PackageResponse>

    ){

        RetrofitClient.api
            .getAllowedPackages()
            .enqueue(callback)

    }

}