package com.wartelsuspas.billing.recorder.queue

import com.wartelsuspas.billing.recorder.RecordingWorker
import com.wartelsuspas.billing.recorder.repository.RecordingRepository

object RecordingQueue {

    private val repository =
        RecordingRepository()

    fun add(task: RecordingTask) {

        repository.insert(task)

    }

    fun next(): RecordingTask? {

        return repository.next()

    }

    fun remove(task: RecordingTask) {

        repository.remove()

    }

    fun size(): Int {

        return repository.count()

    }

    fun enqueue(task: RecordingTask) {

        add(task)

        RecordingWorker.wakeUp()

    }

}