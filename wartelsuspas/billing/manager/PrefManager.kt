package com.wartelsuspas.billing.manager

import android.content.Context

class PrefManager(context: Context) {

    private val prefs =
        context.getSharedPreferences(
            "wartel_pref",
            Context.MODE_PRIVATE
        )

    companion object {

        const val KEY_ADMIN_PASSWORD = "admin_password"

        const val KEY_DEVICE_UUID = "device_uuid"

        const val KEY_CURRENT_SESSION = "current_session"

    }

    // =====================================================
    // Generic
    // =====================================================

    fun putString(
        key: String,
        value: String
    ) {

        prefs.edit()
            .putString(key, value)
            .apply()

    }

    fun getString(
        key: String,
        defaultValue: String = ""
    ): String {

        return prefs.getString(
            key,
            defaultValue
        ) ?: defaultValue

    }

    fun putInt(
        key: String,
        value: Int
    ) {

        prefs.edit()
            .putInt(key, value)
            .apply()

    }

    fun getInt(
        key: String,
        defaultValue: Int = 0
    ): Int {

        return prefs.getInt(
            key,
            defaultValue
        )

    }

    fun putBoolean(
        key: String,
        value: Boolean
    ) {

        prefs.edit()
            .putBoolean(key, value)
            .apply()

    }

    fun getBoolean(
        key: String,
        defaultValue: Boolean = false
    ): Boolean {

        return prefs.getBoolean(
            key,
            defaultValue
        )

    }

    fun remove(
        key: String
    ) {

        prefs.edit()
            .remove(key)
            .apply()

    }

    fun clear() {

        prefs.edit()
            .clear()
            .apply()

    }

    // =====================================================
    // Password Admin
    // =====================================================

    fun getPassword(): String {

        return getString(
            KEY_ADMIN_PASSWORD,
            "123456"
        )


    }

    fun savePassword(
        password: String
    ) {

        putString(
            KEY_ADMIN_PASSWORD,
            password
        )

    }

    // =====================================================
    // Device UUID
    // =====================================================

    fun getDeviceUuid(): String {

        var uuid =
            getString(
                KEY_DEVICE_UUID
            )

        if (uuid.isEmpty()) {

            uuid =
                java.util.UUID
                    .randomUUID()
                    .toString()

            putString(
                KEY_DEVICE_UUID,
                uuid
            )

        }

        return uuid

    }

    fun saveDeviceName(name: String) {

        prefs.edit()

            .putString("device_name", name)

            .apply()

    }

    fun getDeviceName(): String {

        return prefs.getString(
            "device_name",
            "UNREGISTERED"
        )!!

    }

}