package com.driveit.app.domain.repository

import com.driveit.app.domain.entities.RefuelingEntry
import com.driveit.app.domain.entities.RefuelingSummary
import kotlinx.coroutines.flow.Flow
import java.time.LocalDateTime

interface RefuelingRepository {
    // CRUD operations
    suspend fun getRefuelingEntries(): List<RefuelingEntry>
    suspend fun getRefuelingEntry(id: String): RefuelingEntry?
    suspend fun addRefuelingEntry(entry: RefuelingEntry)
    suspend fun updateRefuelingEntry(entry: RefuelingEntry)
    suspend fun deleteRefuelingEntry(id: String)
    fun watchRefuelingEntries(): Flow<List<RefuelingEntry>>
    
    // Filtering
    suspend fun getRefuelingEntriesByVehicle(vehicleId: String): List<RefuelingEntry>
    suspend fun getRefuelingEntriesByDateRange(
        vehicleId: String,
        startDate: LocalDateTime,
        endDate: LocalDateTime
    ): List<RefuelingEntry>
    fun watchRefuelingEntriesByVehicle(vehicleId: String): Flow<List<RefuelingEntry>>
    
    // Statistics
    suspend fun getRefuelingSummary(vehicleId: String): RefuelingSummary
    suspend fun calculateFuelEfficiency(vehicleId: String): Double?
    suspend fun getAverageFuelPrice(vehicleId: String): Double?
}

