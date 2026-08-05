package com.wartelsuspas.billing.kiosk

import android.content.Context

object KioskManager {

    private var initialized = false

    private var kioskEnabled = false

    fun initialize(context: Context) {

        if (initialized) return

        initialized = true

    }

    fun enableRestrictions() {

        kioskEnabled = true

    }

    fun disableRestrictions() {

        kioskEnabled = false

    }

    fun isInitialized(): Boolean {

        return initialized

    }

    fun isKioskEnabled(): Boolean {

        return kioskEnabled

    }

    fun isDeviceOwner(): Boolean {

        return DeviceOwnerManager.isDeviceOwner()

    }

}