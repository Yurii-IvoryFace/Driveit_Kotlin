package com.driveit.app.data.repository

import com.driveit.app.data.local.dao.RefuelingDao
import com.driveit.app.data.local.entities.toDomain
import com.driveit.app.data.local.entities.toEntity
import com.driveit.app.domain.entities.RefuelingEntry
import com.driveit.app.domain.entities.RefuelingSummary
import com.driveit.app.domain.repository.RefuelingRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDateTime
import javax.inject.Inject

class RefuelingRepositoryImpl @Inject constructor(
    private val refuelingDao: RefuelingDao
) : RefuelingRepository {
    
    override suspend fun getRefuelingEntries(): List<RefuelingEntry> {
        return refuelingDao.getRefuelingEntries().map { it.toDomain() }
    }
    
    override suspend fun getRefuelingEntry(id: String): RefuelingEntry? {
        return refuelingDao.getRefuelingEntryById(id)?.toDomain()
    }
    
    override suspend fun addRefuelingEntry(entry: RefuelingEntry) {
        refuelingDao.insertRefuelingEntry(entry.toEntity())
    }
    
    override suspend fun updateRefuelingEntry(entry: RefuelingEntry) {
        refuelingDao.updateRefuelingEntry(entry.toEntity())
    }
    
    override suspend fun deleteRefuelingEntry(id: String) {
        refuelingDao.deleteRefuelingEntryById(id)
    }
    
    override fun watchRefuelingEntries(): Flow<List<RefuelingEntry>> {
        return refuelingDao.getAllRefuelingEntries().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override suspend fun getRefuelingEntriesByVehicle(vehicleId: String): List<RefuelingEntry> {
        return refuelingDao.getRefuelingEntriesByVehicle(vehicleId).map { it.toDomain() }
    }
    
    override suspend fun getRefuelingEntriesByDateRange(
        vehicleId: String,
        startDate: LocalDateTime,
        endDate: LocalDateTime
    ): List<RefuelingEntry> {
        val startEpoch = startDate.toEpochSecond(java.time.ZoneOffset.UTC)
        val endEpoch = endDate.toEpochSecond(java.time.ZoneOffset.UTC)
        return refuelingDao.getRefuelingEntriesByDateRange(vehicleId, startEpoch, endEpoch)
            .map { it.toDomain() }
    }
    
    override fun watchRefuelingEntriesByVehicle(vehicleId: String): Flow<List<RefuelingEntry>> {
        return refuelingDao.watchRefuelingEntriesByVehicle(vehicleId).map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override suspend fun getRefuelingSummary(vehicleId: String): RefuelingSummary {
        val result = refuelingDao.getRefuelingSummary(vehicleId)
        return RefuelingSummary(
            totalRefuelings = result.totalRefuelings,
            totalVolume = result.totalVolume,
            totalCost = result.totalCost,
            averagePricePerLiter = result.avgPricePerLiter,
            averageVolumePerRefueling = result.avgVolumePerRefueling,
            lastRefuelingDate = result.lastRefuelingDate?.let { 
                LocalDateTime.ofEpochSecond(it, 0, java.time.ZoneOffset.UTC) 
            }
        )
    }
    
    override suspend fun calculateFuelEfficiency(vehicleId: String): Double? {
        val efficiencies = refuelingDao.getRecentFuelEfficiencies(vehicleId)
        return if (efficiencies.isNotEmpty()) {
            efficiencies.average()
        } else {
            null
        }
    }
    
    override suspend fun getAverageFuelPrice(vehicleId: String): Double? {
        return refuelingDao.getAverageFuelPrice(vehicleId)
    }
}

