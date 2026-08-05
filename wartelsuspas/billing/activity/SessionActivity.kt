package com.wartelsuspas.billing.activity

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.wartelsuspas.billing.controller.PauseController
import com.wartelsuspas.billing.databinding.ActivitySessionBinding
import com.wartelsuspas.billing.navigation.Navigator
import com.wartelsuspas.billing.service.FinishSessionService
import com.wartelsuspas.billing.service.SessionService
import com.wartelsuspas.billing.service.SyncService
import com.wartelsuspas.billing.util.NetworkUtil
import com.wartelsuspas.billing.recorder.RecordingMetadata
import com.wartelsuspas.billing.recorder.RecordingService
import android.content.pm.PackageManager
import com.wartelsuspas.billing.recorder.RecordingForegroundService

class SessionActivity : AppCompatActivity() {

    companion object {
        private const val TICK = 1000L
        private const val REQUEST_RECORD_AUDIO = 1001
    }

    private lateinit var binding: ActivitySessionBinding

    private lateinit var pauseController: PauseController

    private val handler =
        Handler(Looper.getMainLooper())

    private val timerRunnable =
        object : Runnable {

            override fun run() {

                tick()

                handler.postDelayed(
                    this,
                    TICK
                )

            }

        }

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        binding =
            ActivitySessionBinding.inflate(
                layoutInflater
            )

        setContentView(binding.root)

        val session =
            SessionService.getCurrentSession()

        if (session == null) {
            backToHome()
            return
        }

        if (checkSelfPermission(android.Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {

            requestPermissions(
                arrayOf(
                    android.Manifest.permission.RECORD_AUDIO
                ),
                REQUEST_RECORD_AUDIO
            )
            return
        }

        RecordingService.start(
            this,
            RecordingMetadata(
                sessionId = session.sessionId,
                deviceUuid = session.deviceUuid,
                voucherCode = session.voucherCode,
                startedAt = System.currentTimeMillis()
            )
        )

        binding.txtVoucherCode.text =
            session.voucherCode

        updateTimer()

        pauseController =
            PauseController(binding)

        pauseController.setOnTimeoutListener {

            runOnUiThread {

                Toast.makeText(
                    this,
                    "Koneksi terlalu lama terputus.",
                    Toast.LENGTH_LONG
                ).show()

                SessionService.finishSession()

                backToHome()

            }

        }

        SyncService.setOnTerminatedListener {

            runOnUiThread {

                Toast.makeText(
                    this,
                    "Voucher digunakan pada perangkat lain.",
                    Toast.LENGTH_LONG
                ).show()

                backToHome()

            }

        }

        binding.btnFinishSession.setOnClickListener {

            showFinishDialog()

        }


        handler.post(timerRunnable)

    }

    private fun tick() {

        checkNetwork()

        if (!SessionService.isPaused()) {

            SessionService.consumeSecond()

        }

        updateTimer()

        checkExpired()

    }

    private fun checkNetwork() {

        val connected =
            NetworkUtil.isConnected(this)

        if (connected) {

            if (pauseController.isPaused()) {

                pauseController.resume()

                SyncService.syncNow()

            }

        } else {

            if (!pauseController.isPaused()) {

                pauseController.pause()

            }

        }

    }

    private fun updateTimer() {

        binding.txtTimer.text =
            SessionService
                .getCurrentSession()
                ?.getFormattedTime()
                ?: "--:--"

    }

    private fun checkExpired() {

        if (!SessionService.isExpired()) {
            return
        }

        FinishSessionService.finish { success ->
            runOnUiThread {
                if (success) {
                    SessionService.expireSession()
                    Toast.makeText(
                        this,
                        "Waktu habis",
                        Toast.LENGTH_SHORT
                    ).show()
                    backToHome()
                } else {
                    Toast.makeText(
                        this,
                        "Gagal menyimpan sesi.",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }

    private fun showFinishDialog() {

        val session =
            SessionService.getCurrentSession()
                ?: return

        AlertDialog.Builder(this)

            .setTitle("Selesaikan Sesi")

            .setMessage(
                "Sisa waktu ${session.getFormattedTime()}\n\n" +
                        "Sisa voucher akan tetap tersimpan.\n\n" +
                        "Yakin ingin mengakhiri sesi?"
            )

            .setPositiveButton("SELESAIKAN") { _, _ ->

                FinishSessionService.finish { success ->
                    runOnUiThread {
                        if (success) {
                            SessionService.finishSession()
                            backToHome()
                        } else {
                            Toast.makeText(
                                this,
                                "Gagal menyimpan sisa waktu.",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                }

            }
            .setNegativeButton("BATAL", null)
            .show()

    }

    private fun backToHome() {

        handler.removeCallbacks(timerRunnable)

        pauseController.destroy()

        SyncService.setOnTerminatedListener(null)

        RecordingService.stop(this)

        SessionService.clearSession()

        Navigator.backToHome(this)

    }

    override fun onDestroy() {

        super.onDestroy()

        handler.removeCallbacks(timerRunnable)

        pauseController.destroy()

        SyncService.setOnTerminatedListener(null)

    }

}