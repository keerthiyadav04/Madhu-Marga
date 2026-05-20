package com.example.myapplication.data

import kotlinx.coroutines.flow.Flow

class BeekeepingRepository(private val dao: BeekeepingDao) {
    val allHives: Flow<List<Hive>> = dao.getAllHives()
    val allHarvestLogs: Flow<List<HarvestLog>> = dao.getAllHarvestLogs()
    val allInspectionLogs: Flow<List<InspectionLog>> = dao.getAllInspectionLogs()

    suspend fun insertHive(hive: Hive) = dao.insertHive(hive)
    
    fun getInspectionLogs(hiveId: Int): Flow<List<InspectionLog>> = dao.getInspectionLogsForHive(hiveId)
    suspend fun insertInspectionLog(log: InspectionLog) = dao.insertInspectionLog(log)
    
    fun getHarvestLogs(hiveId: Int): Flow<List<HarvestLog>> = dao.getHarvestLogsForHive(hiveId)
    suspend fun insertHarvestLog(log: HarvestLog) = dao.insertHarvestLog(log)
}
