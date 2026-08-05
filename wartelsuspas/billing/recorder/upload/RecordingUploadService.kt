package com.wartelsuspas.billing.recorder.upload

import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface RecordingUploadService {

    @Multipart
    @POST("recordings")

    fun upload(

        @Part billingId: MultipartBody.Part,

        @Part deviceUuid: MultipartBody.Part,

        @Part audio: MultipartBody.Part

    ): Call<RecordingUploadResponse>

}