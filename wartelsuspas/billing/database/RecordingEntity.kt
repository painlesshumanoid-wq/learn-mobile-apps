package com.wartelsuspas.billing.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recording_queue")
data class RecordingEntity(

    @PrimaryKey(autoGenerate = true)
    val id:Long=0,

    val sessionId:String,

    val deviceUuid:String,

    val voucherCode:String,

    val filePath:String,

    val retry:Int=0,
    val createdAt:Long =
        System.currentTimeMillis()
)