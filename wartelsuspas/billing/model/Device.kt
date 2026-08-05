package com.wartelsuspas.billing.model

data class Device(

    val deviceUuid: String,

    var deviceName: String,

    var appVersion: String,

    var online: Boolean

) {

    fun isRegistered(): Boolean {

        return deviceName.isNotBlank()

    }

    fun setOffline() {

        online = false

    }

    fun setOnline() {

        online = true

    }

}