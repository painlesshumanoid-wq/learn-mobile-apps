package com.wartelsuspas.billing.recorder.processor

import android.content.Context
import android.util.Log
import com.wartelsuspas.billing.recorder.RecorderManager
import com.wartelsuspas.billing.recorder.RecordingWorker
import com.wartelsuspas.billing.recorder.converter.PcmToWavConverter
import com.wartelsuspas.billing.recorder.file.RecordingFileManager
import com.wartelsuspas.billing.recorder.queue.RecordingQueue
import com.wartelsuspas.billing.recorder.queue.RecordingTask
import java.io.File

object RecordingProcessor {

    fun process(
        context: Context
    ) {

        Thread {

            val metadata =
                RecorderManager.getMetadata()
                    ?: return@Thread

            RecorderManager.stop()

            val pcm = File(metadata.micFile)
            Log.d("Recorder", "PCM = ${pcm.absolutePath}")
            Log.d("Recorder", "PCM Exists = ${pcm.exists()}")
            Log.d("Recorder", "PCM Size = ${pcm.length()}")

            if (!pcm.exists())
                return@Thread

            val wav =
                RecordingFileManager.createWavFile(
                    context,
                    metadata.sessionId
                )

            try {
                PcmToWavConverter.convert(pcm, wav)
                Log.d("Recorder", "WAV = ${wav.absolutePath}")
                Log.d("Recorder", "WAV Exists = ${wav.exists()}")
                Log.d("Recorder", "WAV Size = ${wav.length()}")
            } catch (e: Exception) {
                e.printStackTrace()
                return@Thread
            }

           // pcm.delete()

            RecordingQueue.enqueue(

                RecordingTask(

                    sessionId = metadata.sessionId,

                    deviceUuid = metadata.deviceUuid,

                    voucherCode = metadata.voucherCode,

                    filePath = wav.absolutePath

                )

            )

        }.start()

    }

}