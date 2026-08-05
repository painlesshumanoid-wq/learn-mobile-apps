package com.wartelsuspas.billing.recorder

import android.util.Log
import com.wartelsuspas.billing.recorder.queue.RecordingQueue

object RecordingWorker {

    @Volatile
    private var running = false

    private val lock = Any()

    fun wakeUp() {

        synchronized(lock) {

            if (running) {
                return
            }

            running = true

        }

        Thread {

            try {

                processQueue()

            } finally {

                synchronized(lock) {

                    running = false

                }

            }

        }.start()

    }

    private fun processQueue() {

        while (true) {

            val task =
                RecordingQueue.next()
                    ?: break

            try {

                Log.d(
                    "RecordingWorker",
                    "Uploading ${task.filePath}"
                )

                /*
                 * TODO
                 * Upload ke Laravel
                 *
                 * Jika berhasil:
                 * RecordingQueue.remove(task)
                 *
                 * Jika gagal:
                 * break
                 */

                RecordingQueue.remove(task)

            } catch (e: Exception) {

                Log.e(
                    "RecordingWorker",
                    "Upload gagal",
                    e
                )

                break

            }

        }

    }

    fun isRunning(): Boolean {

        return running

    }

}