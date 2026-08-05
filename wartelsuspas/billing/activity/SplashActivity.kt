package com.wartelsuspas.billing.activity

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.wartelsuspas.billing.activity.MainActivity
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.TextView
import android.widget.Toast
import com.wartelsuspas.billing.R
import com.wartelsuspas.billing.download.ApkDownloader
import com.wartelsuspas.billing.network.response.LatestReleaseResponse
import com.wartelsuspas.billing.security.ChecksumUtil
import com.wartelsuspas.billing.service.OtaService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import android.widget.ProgressBar
import com.wartelsuspas.billing.manager.DeviceOwnerManager
import com.wartelsuspas.billing.service.StartupService

class SplashActivity : AppCompatActivity() {
    private lateinit var txtStatus: TextView
    private lateinit var txtProgress: TextView
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        txtStatus = findViewById(R.id.txtStatus)
        txtProgress = findViewById(R.id.txtProgress)
        progressBar = findViewById(R.id.progressBar)

        StartupService.start(
            context = this,
            onStatus = {
                runOnUiThread {
                    txtStatus.text = it
                }
            },

            onProgress = { progress ->

                runOnUiThread {

                    txtProgress.text = "$progress %"

                    progressBar.progress = progress

                }

            },

            onFinished = {
                runOnUiThread {

                    val owner = DeviceOwnerManager(this)

                    if (!owner.isAdminActive()) {

                        txtStatus.text = "Device Admin belum aktif"

                    } else if (!owner.isDeviceOwner()) {

                        txtStatus.text = "Mode Device Owner belum aktif"

                    } else {

                        txtStatus.text = "Device Owner aktif"

                    }
                    startMain()
                }
            }
        )
    }


    private fun startMain(){
        startActivity(
            Intent(
                this,
                MainActivity::class.java
            )
        )
        finish()
    }

    private fun setStatus(text: String) {

        runOnUiThread {

            txtStatus.text = text

        }

    }

}