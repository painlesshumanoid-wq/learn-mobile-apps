package com.wartelsuspas.billing.recorder

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.wartelsuspas.billing.R

class RecordingForegroundService : Service() {

    companion object {

        const val CHANNEL_ID = "recording"

    }

    override fun onCreate() {
        super.onCreate()

        createChannel()

        startForeground(

            99,

            createNotification()

        )
    }

    override fun onStartCommand(

        intent: Intent?,

        flags: Int,

        startId: Int

    ): Int {

        return START_STICKY

    }

    override fun onDestroy() {

        RecorderManager.stop()

        super.onDestroy()

    }

    override fun onBind(intent: Intent?): IBinder? {

        return null

    }

    private fun createNotification(): Notification {

        return NotificationCompat.Builder(

            this,

            CHANNEL_ID

        )

            .setSmallIcon(R.mipmap.ic_launcher)

            .setContentTitle("Billing")

            .setContentText("Perekaman sedang berjalan")

            .build()

    }

    private fun createChannel() {

        if (

            Build.VERSION.SDK_INT >=

            Build.VERSION_CODES.O

        ) {

            val channel = NotificationChannel(

                CHANNEL_ID,

                "Recording",

                NotificationManager.IMPORTANCE_LOW

            )

            val manager =

                getSystemService(

                    NotificationManager::class.java

                )

            manager.createNotificationChannel(

                channel

            )

        }

    }

}