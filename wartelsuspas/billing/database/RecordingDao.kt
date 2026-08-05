package com.wartelsuspas.billing.database

import androidx.room.*

@Dao
interface RecordingDao {

    @Insert
    fun insert(
        entity: RecordingEntity
    )

    @Update
    fun update(
        entity: RecordingEntity
    )

    @Query(
        "SELECT * FROM recording_queue ORDER BY id ASC LIMIT 1"
    )
    fun next(): RecordingEntity?

    @Delete
    fun delete(
        entity: RecordingEntity
    )

    @Query(
        "SELECT COUNT(*) FROM recording_queue"
    )
    fun count():Int

}