package com.wartelsuspas.billing.recorder

import android.content.Context
import com.wartelsuspas.billing.recorder.converter.PcmToWavConverter
import com.wartelsuspas.billing.recorder.file.RecordingFileManager
import com.wartelsuspas.billing.recorder.processor.RecordingProcessor
import com.wartelsuspas.billing.recorder.queue.RecordingQueue
import com.wartelsuspas.billing.recorder.queue.RecordingTask
import java.io.File

object RecordingService {

    fun start(

        context: Context,

        metadata: RecordingMetadata

    ) {

        if (RecorderManager.isRecording()) {
            return
        }

        val micFile = RecordingFileManager.createMicFile(

            context,

            metadata.sessionId

        )

        metadata.micFile = micFile.absolutePath

        RecorderManager.initialize(

            MicRecorderEngine(

                micFile

            )

        )

        RecorderManager.start(

            metadata

        )

    }

    fun stop(context: Context) {
        RecordingProcessor.process(
            context
        )
    }

}