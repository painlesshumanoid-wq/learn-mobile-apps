package com.wartelsuspas.billing.database

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(

    entities = [

        RecordingEntity::class

    ],

    version = 1

)

abstract class BillingDatabase:RoomDatabase(){

    abstract fun recordingDao():RecordingDao

}