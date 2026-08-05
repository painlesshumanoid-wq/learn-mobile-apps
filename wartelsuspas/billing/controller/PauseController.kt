package com.wartelsuspas.billing.controller

import android.os.Handler
import android.os.Looper
import android.view.View
import com.wartelsuspas.billing.databinding.ActivitySessionBinding
import com.wartelsuspas.billing.service.SessionService

class PauseController(

    private val binding: ActivitySessionBinding

) {

    companion object {

        private const val PAUSE_TIMEOUT = 10

    }

    private val handler =
        Handler(Looper.getMainLooper())

    private var countdown = PAUSE_TIMEOUT

    private var running = false

    private var onTimeout: (() -> Unit)? = null

    fun setOnTimeoutListener(
        listener: (() -> Unit)?
    ) {

        onTimeout = listener

    }

    fun pause() {

        if (running) {
            return
        }

        running = true

        SessionService.pauseSession()

        countdown = PAUSE_TIMEOUT

        binding.layoutPause.visibility = View.VISIBLE

        updateCountdown()

        handler.postDelayed(
            timerRunnable,
            1000
        )

    }

    fun resume() {

        if (!running) {
            return
        }

        running = false

        handler.removeCallbacks(timerRunnable)

        binding.layoutPause.visibility = View.GONE

        SessionService.resumeSession()

    }

    fun isPaused(): Boolean {

        return running

    }

    fun destroy() {

        running = false

        handler.removeCallbacks(timerRunnable)

    }

    private fun updateCountdown() {

        binding.txtPauseCountdown.text =
            countdown.toString()

    }

    private val timerRunnable =
        object : Runnable {

            override fun run() {

                if (!running) {
                    return
                }

                countdown--

                updateCountdown()

                if (countdown <= 0) {

                    running = false

                    binding.layoutPause.visibility =
                        View.GONE

                    onTimeout?.invoke()

                    return

                }

                handler.postDelayed(
                    this,
                    1000
                )

            }

        }

}