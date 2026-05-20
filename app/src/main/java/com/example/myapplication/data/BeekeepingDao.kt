package com.example.myapplication.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface BeekeepingDao {
    @Query("SELECT * FROM hives")
    fun getAllHives(): Flow<List<Hive>>

    @Insert
    suspend fun insertHive(hive: Hive)

    @Query("SELECT * FROM inspection_logs WHERE hiveId = :hiveId ORDER BY date DESC")
    fun getInspectionLogsForHive(hiveId: Int): Flow<List<InspectionLog>>

    @Query("SELECT * FROM inspection_logs ORDER BY date DESC")
    fun getAllInspectionLogs(): Flow<List<InspectionLog>>

    @Insert
    suspend fun insertInspectionLog(log: InspectionLog)

    @Query("SELECT * FROM harvest_logs WHERE hiveId = :hiveId ORDER BY date DESC")
    fun getHarvestLogsForHive(hiveId: Int): Flow<List<HarvestLog>>

    @Query("SELECT * FROM harvest_logs ORDER BY date DESC")
    fun getAllHarvestLogs(): Flow<List<HarvestLog>>

    @Insert
    suspend fun insertHarvestLog(log: HarvestLog)
}
