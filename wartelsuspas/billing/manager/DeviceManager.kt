package com.wartelsuspas.billing.manager

import com.wartelsuspas.billing.model.Device
import com.wartelsuspas.billing.BuildConfig
class DeviceManager(
    private val prefManager: PrefManager
) {

    private var currentDevice: Device? = null

    fun initialize() {

        val uuid = prefManager.getDeviceUuid()

        currentDevice = Device(
            deviceUuid = uuid,
            deviceName = "",
            appVersion = BuildConfig.VERSION_NAME,
            online = false
        )
    }

    fun isInitialized(): Boolean {

        return currentDevice != null

    }
    fun register(deviceName: String) {

        currentDevice?.deviceName = deviceName

    }

    fun getDeviceUuid(): String {

        return currentDevice?.deviceUuid ?: ""

    }

    fun getDeviceName(): String {

        return currentDevice?.deviceName ?: ""

    }

    fun getDevice(): Device? {
        return currentDevice
    }

    fun setDeviceName(name: String) {
        currentDevice?.deviceName = name
    }

    fun setOnline() {
        currentDevice?.setOnline()
    }

    fun setOffline() {
        currentDevice?.setOffline()
    }

}