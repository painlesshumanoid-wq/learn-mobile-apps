package com.wartelsuspas.billing.network.api

import com.wartelsuspas.billing.network.request.*
import com.wartelsuspas.billing.network.response.*
import com.wartelsuspas.billing.network.response.LatestReleaseResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface WartelApi {

    @POST("session/start")
    fun startSession(
        @Body request: StartSessionRequest
    ): Call<StartSessionResponse>

    @POST("session/sync")
    fun sync(
        @Body request: SyncRequest
    ): Call<SyncResponse>

    @POST("session/finish")
    fun finishSession(
        @Body request: SyncRequest
    ): Call<SyncResponse>

    @POST("device/register")
    fun registerDevice(
        @Body request: RegisterDeviceRequest
    ): Call<RegisterDeviceResponse>

    @POST("device/heartbeat")
    fun heartbeat(
        @Body request: HeartbeatRequest
    ): Call<HeartbeatResponse>

    @POST("device/info")
    fun deviceInfo(
        @Body request: DeviceInfoRequest
    ): Call<DeviceInfoResponse>

    @GET("device/packages")
    fun getAllowedPackages(): Call<PackageResponse>

    @GET("deployment/latest")
    fun latestRelease(): Call<LatestReleaseResponse>

    @POST("voucher/start")
    fun startVoucher(
        @Body request:VoucherStartRequest
    ): Call<VoucherStartResponse>
}