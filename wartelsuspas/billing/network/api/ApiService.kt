package com.wartelsuspas.billing.network.api

import com.wartelsuspas.billing.network.request.StartSessionRequest
import com.wartelsuspas.billing.network.request.SyncRequest
import com.wartelsuspas.billing.network.response.StartSessionResponse
import com.wartelsuspas.billing.network.response.SyncResponse
import com.wartelsuspas.billing.network.result.ApiResult

interface ApiService {

    fun startSession(
        request: StartSessionRequest
    ): ApiResult<StartSessionResponse>

    fun sync(
        request: SyncRequest
    ): ApiResult<SyncResponse>

}