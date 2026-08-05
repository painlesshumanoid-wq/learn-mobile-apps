package com.wartelsuspas.billing.database.manager

import android.content.Context
import androidx.room.Room
import com.wartelsuspas.billing.database.BillingDatabase

object DatabaseManager {

    lateinit var db:BillingDatabase

    fun initialize(

        context:Context

    ){

        db=

            Room.databaseBuilder(

                context,

                BillingDatabase::class.java,

                "wartel.db"

            )

                .fallbackToDestructiveMigration()

                .build()

    }

}