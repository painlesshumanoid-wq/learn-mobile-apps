package com.wartelsuspas.billing.network.response

data class LatestReleaseResponse(

    val success: Boolean,

    val data: LatestReleaseData?

)

data class LatestReleaseData(

    val package_name: String,

    val version: String,

    val version_code: Int,

    val checksum: String,

    val apk_size: Long,
    val download_url: String

)