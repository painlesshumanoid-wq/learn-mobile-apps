package com.wartelsuspas.billing.kiosk

import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Context

object DeviceOwnerManager {

    private var initialized = false

    private var devicePolicyManager: DevicePolicyManager? = null

    private var adminComponent: ComponentName? = null

    fun initialize(context: Context) {

        if (initialized) return

        devicePolicyManager =

            context.getSystemService(
                DevicePolicyManager::class.java
            )

        initialized = true

    }

    fun isInitialized(): Boolean {

        return initialized

    }

    fun isDeviceOwner(): Boolean {

        return devicePolicyManager != null

    }

}