package com.wartelsuspas.billing.database.bootstrap

import android.content.Context
import android.util.Log
import com.wartelsuspas.billing.kiosk.KioskManager
import com.wartelsuspas.billing.kiosk.DeviceOwnerManager
import com.wartelsuspas.billing.database.manager.DatabaseManager

object AppBootstrap {

    private var initialized = false

    fun initialize(context: Context) {

        if (initialized) return

        initialized = true

        KioskManager.initialize(context)
        DeviceOwnerManager.initialize(context)
        DatabaseManager.initialize(context)

        Log.d("BOOTSTRAP","Application Initialized")

    }

    fun isInitialized(): Boolean {

        return initialized

    }

}