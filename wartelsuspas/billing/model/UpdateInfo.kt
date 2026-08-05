package com.wartelsuspas.billing.model

import java.io.File

data class UpdateInfo(

    val version: String,

    val versionCode: Int,

    val apk: File

)