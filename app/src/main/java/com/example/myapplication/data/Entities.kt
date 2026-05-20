package com.example.myapplication.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "hives")
data class Hive(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val tagId: String,
    val location: String,
    val dateAdded: Long = System.currentTimeMillis()
)

@Entity(tableName = "inspection_logs")
data class InspectionLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val hiveId: Int,
    val date: Long = System.currentTimeMillis(),
    val queenSeen: Boolean,
    val pestsSeen: Boolean,
    val activityLevel: String, // Low, Medium, High
    val notes: String
)

@Entity(tableName = "harvest_logs")
data class HarvestLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val hiveId: Int,
    val date: Long = System.currentTimeMillis(),
    val quantity: Double
)
