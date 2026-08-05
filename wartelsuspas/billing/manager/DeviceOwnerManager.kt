package com.wartelsuspas.billing.manager

import android.app.admin.DevicePolicyManager
import android.content.ComponentName
import android.content.Context
import android.os.Build
import com.wartelsuspas.billing.admin.WartelDeviceAdminReceiver

class DeviceOwnerManager(
    private val context: Context
) {

    private val dpm =
        context.getSystemService(
            DevicePolicyManager::class.java
        )

    private val admin =
        ComponentName(
            context,
            WartelDeviceAdminReceiver::class.java
        )

    fun isAdminActive(): Boolean {

        return dpm.isAdminActive(admin)

    }

    fun isDeviceOwner(): Boolean {

        return dpm.isDeviceOwnerApp(
            context.packageName
        )

    }

    fun applyWhitelist(
        packages: List<String>
    ) {

        if (!isDeviceOwner())
            return

        dpm.setLockTaskPackages(
            admin,
            packages.toTypedArray()
        )

    }

    fun startKiosk() {

        if (!isDeviceOwner())
            return

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {

            dpm.setLockTaskFeatures(
                admin,
                DevicePolicyManager.LOCK_TASK_FEATURE_NONE
            )

        }

    }

}