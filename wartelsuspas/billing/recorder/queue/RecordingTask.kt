package com.wartelsuspas.billing.recorder.queue

data class RecordingTask(

    val sessionId:String,

    val deviceUuid:String,

    val voucherCode:String,

    val filePath:String,

    var retry:Int=0

)