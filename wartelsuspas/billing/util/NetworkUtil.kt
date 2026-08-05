package com.wartelsuspas.billing.util

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities

object NetworkUtil {

    fun isConnected(context: Context): Boolean {

        val connectivityManager =
            context.getSystemService(
                Context.CONNECTIVITY_SERVICE
            ) as ConnectivityManager

        val network =
            connectivityManager.activeNetwork
                ?: return false

        val capability =
            connectivityManager.getNetworkCapabilities(network)
                ?: return false

        return capability.hasCapability(
            NetworkCapabilities.NET_CAPABILITY_INTERNET
        ) &&
                capability.hasCapability(
                    NetworkCapabilities.NET_CAPABILITY_VALIDATED
                )

    }

}

