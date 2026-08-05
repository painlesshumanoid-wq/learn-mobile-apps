package com.wartelsuspas.billing.recorder


import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import android.util.Log
import java.io.File
import java.io.FileOutputStream

class MicRecorderEngine(

    private val outputFile: File

) : RecorderEngine {

    companion object {

        private const val SAMPLE_RATE = 44100

    }

    private var audioRecord: AudioRecord? = null

    private var recording = false

    private var thread: Thread? = null

    override fun start() {

        val bufferSize = AudioRecord.getMinBufferSize(

            SAMPLE_RATE,

            AudioFormat.CHANNEL_IN_MONO,

            AudioFormat.ENCODING_PCM_16BIT

        )


        audioRecord = AudioRecord(
            MediaRecorder.AudioSource.VOICE_RECOGNITION,
            SAMPLE_RATE,
            AudioFormat.CHANNEL_IN_MONO,
            AudioFormat.ENCODING_PCM_16BIT,
            bufferSize * 2
        )

        if (audioRecord?.state != AudioRecord.STATE_INITIALIZED) {

            Log.e("Recorder", "AudioRecord gagal diinisialisasi")

            return

        }

        audioRecord?.startRecording()

        Log.d("Recorder", "State=${audioRecord?.state}")
        Log.d("Recorder", "RecordingState=${audioRecord?.recordingState}")

        recording = true

        thread = Thread {

            writePcm(

                audioRecord!!,

                outputFile,

                bufferSize

            )

        }

        thread?.start()

    }

    override fun stop() {

        recording = false

        audioRecord?.stop()

        thread?.join()

        audioRecord?.release()

        audioRecord = null

    }

    private fun writePcm(

        recorder: AudioRecord,

        file: File,

        bufferSize: Int

    ) {

        val buffer = ByteArray(bufferSize * 2)

        val output = FileOutputStream(file)

        try {

            while (recording) {

                val read = recorder.read(

                    buffer,

                    0,

                    buffer.size

                )

                if (read > 0) {
                    Log.d(
                        "Recorder",
                        "Read = $read  first=${buffer[0]} second=${buffer[1]}"
                    )
                    output.write(

                        buffer,

                        0,

                        read

                    )

                }

            }

        } catch (e: Exception) {

            Log.e(

                "Recorder",

                "Mic Recorder Error",

                e

            )

        } finally {

            output.flush()

            output.close()

        }

    }

}