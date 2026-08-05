package com.wartelsuspas.billing.recorder

object RecorderManager {

    private var engine: RecorderEngine? = null

    private var metadata: RecordingMetadata? = null

    fun initialize(

        recorder: RecorderEngine

    ) {

        engine = recorder

    }

    fun start(

        recordingMetadata: RecordingMetadata

    ) {

        metadata = recordingMetadata

        engine?.start()

    }

    fun stop() {

        metadata?.apply {

            finishedAt = System.currentTimeMillis()

            duration =

                finishedAt - startedAt

        }

        engine?.stop()

        metadata = null

    }

    fun getMetadata(): RecordingMetadata? {

        return metadata

    }

    fun isRecording(): Boolean {

        return metadata != null

    }
}