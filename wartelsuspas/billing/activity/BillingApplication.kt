package com.wartelsuspas.billing.activity

import android.app.Application
import com.wartelsuspas.billing.database.bootstrap.AppBootstrap
import com.wartelsuspas.billing.recorder.RecordingWorker

class BillingApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        AppBootstrap.initialize(this)

    }

}