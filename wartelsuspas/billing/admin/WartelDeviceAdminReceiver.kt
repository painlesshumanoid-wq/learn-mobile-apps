package com.wartelsuspas.billing.admin

import android.app.admin.DeviceAdminReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

class WartelDeviceAdminReceiver : DeviceAdminReceiver() {

    override fun onEnabled(
        context: Context,
        intent: Intent
    ) {

        Toast.makeText(
            context,
            "Device Admin aktif",
            Toast.LENGTH_SHORT
        ).show()

    }

    override fun onDisabled(
        context: Context,
        intent: Intent
    ) {

        Toast.makeText(
            context,
            "Device Admin dinonaktifkan",
            Toast.LENGTH_SHORT
        ).show()

    }

    override fun onProfileProvisioningComplete(
        context: Context,
        intent: Intent
    ) {

        Toast.makeText(
            context,
            "Provisioning selesai",
            Toast.LENGTH_LONG
        ).show()

    }

    override fun onLockTaskModeEntering(
        context: Context,
        intent: Intent,
        pkg: String
    ) {

        Toast.makeText(
            context,
            "Kiosk Mode",
            Toast.LENGTH_SHORT
        ).show()

    }

}