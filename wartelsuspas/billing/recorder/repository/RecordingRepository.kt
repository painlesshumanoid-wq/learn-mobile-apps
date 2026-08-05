package com.wartelsuspas.billing.recorder.repository

import com.wartelsuspas.billing.database.manager.DatabaseManager
import com.wartelsuspas.billing.database.RecordingEntity
import com.wartelsuspas.billing.recorder.queue.RecordingTask

class RecordingRepository {

    private val dao =
        DatabaseManager.db.recordingDao()

    fun insert(task: RecordingTask) {

        dao.insert(

            RecordingEntity(

                sessionId = task.sessionId,

                deviceUuid = task.deviceUuid,

                voucherCode = task.voucherCode,

                filePath = task.filePath,

                retry = task.retry

            )

        )

    }

    fun next(): RecordingTask? {

        val entity =
            dao.next()
                ?: return null

        return RecordingTask(

            sessionId = entity.sessionId,

            deviceUuid = entity.deviceUuid,

            voucherCode = entity.voucherCode,

            filePath = entity.filePath,

            retry = entity.retry

        )

    }

    fun remove() {

        val entity =
            dao.next()
                ?: return

        dao.delete(entity)

    }

    fun count(): Int {

        return dao.count()

    }

}