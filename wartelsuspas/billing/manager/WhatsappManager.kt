package com.wartelsuspas.billing.manager

import android.content.Context
import android.content.Intent
import android.widget.Toast

object WhatsappManager {

    private const val WHATSAPP = "com.whatsapp"

    private const val WHATSAPP_BUSINESS = "com.whatsapp.w4b"

    fun open(context: Context) {

        val packageManager = context.packageManager

        var launchIntent =
            packageManager.getLaunchIntentForPackage(
                WHATSAPP
            )

        if (launchIntent == null) {

            launchIntent =
                packageManager.getLaunchIntentForPackage(
                    WHATSAPP_BUSINESS
                )

        }

        if (launchIntent != null) {

            context.startActivity(
                launchIntent
            )

        } else {

            Toast.makeText(

                context,

                "WhatsApp tidak ditemukan",

                Toast.LENGTH_SHORT

            ).show()

        }

    }

}