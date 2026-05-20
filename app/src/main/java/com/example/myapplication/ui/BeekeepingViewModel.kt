package com.example.myapplication.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class BeekeepingViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: BeekeepingRepository
    
    // Using StateFlow for reactive UI updates
    val allHives: StateFlow<List<Hive>>
    val allHarvestLogs: StateFlow<List<HarvestLog>>
    val allInspectionLogs: StateFlow<List<InspectionLog>>

    init {
        val dao = AppDatabase.getDatabase(application).beekeepingDao()
        repository = BeekeepingRepository(dao)
        
        allHives = repository.allHives
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
        allHarvestLogs = repository.allHarvestLogs
            .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
        allInspectionLogs = repository.allInspectionLogs
            .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
    }

    fun addHive(tagId: String, location: String) {
        viewModelScope.launch {
            repository.insertHive(Hive(tagId = tagId, location = location))
        }
    }

    fun addInspection(hiveId: Int, queenSeen: Boolean, pestsSeen: Boolean, activityLevel: String, notes: String) {
        viewModelScope.launch {
            repository.insertInspectionLog(
                InspectionLog(
                    hiveId = hiveId,
                    queenSeen = queenSeen,
                    pestsSeen = pestsSeen,
                    activityLevel = activityLevel,
                    notes = notes
                )
            )
        }
    }

    fun addHarvest(hiveId: Int, quantity: Double) {
        viewModelScope.launch {
            repository.insertHarvestLog(HarvestLog(hiveId = hiveId, quantity = quantity))
        }
    }

    fun getInspectionsForHive(hiveId: Int): Flow<List<InspectionLog>> = repository.getInspectionLogs(hiveId)
}
