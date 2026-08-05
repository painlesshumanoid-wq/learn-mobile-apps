package com.wartelsuspas.billing.recorder.file

import android.content.Context
import java.io.File

object RecordingFileManager {

    fun createMicFile(
        context: Context,
        sessionId: String
    ): File {

        val dir = File(
            context.filesDir,
            "recordings"
        )

        if (!dir.exists()) {
            dir.mkdirs()
        }

        return File(
            dir,
            "${sessionId}_mic.pcm"
        )
    }

    fun createWavFile(
        context: Context,
        sessionId: String
    ): File {

        val dir = File(
            context.filesDir,
            "recordings"
        )

        if (!dir.exists())
            dir.mkdirs()

        return File(
            dir,
            "${sessionId}.wav"
        )
    }

}