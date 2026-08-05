package com.wartelsuspas.billing.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.wartelsuspas.billing.service.SessionService
import android.os.Handler
import android.os.Looper
import com.wartelsuspas.billing.manager.PrefManager
import com.wartelsuspas.billing.service.HeartbeatService
import android.os.Build
import com.wartelsuspas.billing.manager.DeviceOwnerManager
import com.wartelsuspas.billing.network.response.PackageResponse
import com.wartelsuspas.billing.service.PackageService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import android.util.Log
import com.wartelsuspas.billing.R
import com.wartelsuspas.billing.download.ApkDownloader
import com.wartelsuspas.billing.network.response.LatestReleaseResponse
import com.wartelsuspas.billing.security.ChecksumUtil
import com.wartelsuspas.billing.service.OtaService
import androidx.appcompat.app.AlertDialog
import com.wartelsuspas.billing.installer.ApkInstaller
import com.wartelsuspas.billing.manager.UpdateManager

class MainActivity : AppCompatActivity() {

    companion object {
        private const val HEARTBEAT_INTERVAL = 60_000L
    }

    private val handler =
        Handler(Looper.getMainLooper())

    private val heartbeatRunnable =
        object : Runnable{

            override fun run() {

                HeartbeatService.send(
                    PrefManager(this@MainActivity)
                )

                handler.postDelayed(
                    this,
                    HEARTBEAT_INTERVAL
                )

            }

        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        PackageService.getPackages(

            object : Callback<PackageResponse>{

                override fun onResponse(

                    call: Call<PackageResponse>,

                    response: Response<PackageResponse>

                ) {

                    if(!response.isSuccessful)
                        return

                    val body =
                        response.body()
                            ?: return

                    val owner = DeviceOwnerManager(this@MainActivity)

                    owner.applyWhitelist(
                        body.packages
                    )

        //            owner.startKiosk()

                    if (owner.isDeviceOwner()) {
        //                enterKioskMode()
                    }

                }

                override fun onFailure(

                    call: Call<PackageResponse>,

                    t: Throwable

                ) {

                }

            }

        )
    //    enterKioskMode()
        checkPendingUpdate()
        // Jika aplikasi restart/crash saat session masih ada,
        // jangan lanjutkan session. Wajib scan ulang.
        if (SessionService.getCurrentSession() != null) {

            SessionService.clearSession()

            Toast.makeText(
                this,
                "Perangkat restart.\nSilakan scan ulang voucher.",
                Toast.LENGTH_LONG
            ).show()
        }

        val pref = PrefManager(this)
        if (pref.getDeviceName() != "UNREGISTERED") {
            handler.post(
                heartbeatRunnable
            )
        }

        val btnMulai = findViewById<Button>(R.id.btnMulai)
        val btnSetting = findViewById<Button>(R.id.btnSetting)

        btnMulai.setOnClickListener {
            startActivity(
                Intent(
                    this,
                    ScanQrActivity::class.java
                )
            )
        }

        btnSetting.setOnClickListener {
            startActivity(
                Intent(
                    this,
                    PasswordActivity::class.java
                )
            )
        }


    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacks(
            heartbeatRunnable
        )
    }

    private fun enterKioskMode() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {

            try {

                if (!isInLockTaskMode()) {

                    startLockTask()

                }

            } catch (e: Exception) {

                e.printStackTrace()

            }

        }

    }

    private fun isInLockTaskMode(): Boolean {

        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {

            getSystemService(android.app.ActivityManager::class.java)
                .lockTaskModeState != android.app.ActivityManager.LOCK_TASK_MODE_NONE

        } else {

            false

        }

    }

    private fun checkPendingUpdate() {

        val update = UpdateManager.get()
            ?: return

        AlertDialog.Builder(this)

            .setTitle("Pembaruan Aplikasi")

            .setMessage(

                "Versi ${update.version} siap dipasang.\n\nInstall sekarang?"

            )

            .setCancelable(false)

            .setPositiveButton("Install") { _, _ ->

                ApkInstaller.install(

                    this,

                    update.apk

                )

            }

            .setNegativeButton("Nanti", null)

            .show()

    }

}