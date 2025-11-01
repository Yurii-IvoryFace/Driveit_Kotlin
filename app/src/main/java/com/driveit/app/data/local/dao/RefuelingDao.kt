package com.driveit.app.data.local.dao

import androidx.room.*
import com.driveit.app.data.local.entities.RefuelingEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RefuelingDao {
    @Query("SELECT * FROM refueling_entries ORDER BY date DESC")
    fun getAllRefuelingEntries(): Flow<List<RefuelingEntity>>
    
    @Query("SELECT * FROM refueling_entries ORDER BY date DESC")
    suspend fun getRefuelingEntries(): List<RefuelingEntity>
    
    @Query("SELECT * FROM refueling_entries WHERE id = :id")
    suspend fun getRefuelingEntryById(id: String): RefuelingEntity?
    
    @Query("SELECT * FROM refueling_entries WHERE vehicleId = :vehicleId ORDER BY date DESC")
    suspend fun getRefuelingEntriesByVehicle(vehicleId: String): List<RefuelingEntity>
    
    @Query("SELECT * FROM refueling_entries WHERE vehicleId = :vehicleId ORDER BY date DESC")
    fun watchRefuelingEntriesByVehicle(vehicleId: String): Flow<List<RefuelingEntity>>
    
    @Query("""
        SELECT * FROM refueling_entries 
        WHERE vehicleId = :vehicleId AND date BETWEEN :startDate AND :endDate 
        ORDER BY date DESC
    """)
    suspend fun getRefuelingEntriesByDateRange(
        vehicleId: String,
        startDate: Long,
        endDate: Long
    ): List<RefuelingEntity>
    
    @Query("""
        SELECT COUNT(*) as totalRefuelings,
               COALESCE(SUM(volumeLiters), 0) as totalVolume,
               COALESCE(SUM(totalAmount), 0) as totalCost,
               COALESCE(AVG(pricePerLiter), 0) as avgPricePerLiter,
               COALESCE(AVG(volumeLiters), 0) as avgVolumePerRefueling,
               MAX(date) as lastRefuelingDate
        FROM refueling_entries 
        WHERE vehicleId = :vehicleId
    """)
    suspend fun getRefuelingSummary(vehicleId: String): RefuelingSummaryResult
    
    @Query("SELECT AVG(pricePerLiter) FROM refueling_entries WHERE vehicleId = :vehicleId")
    suspend fun getAverageFuelPrice(vehicleId: String): Double?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRefuelingEntry(entry: RefuelingEntity)
    
    @Update
    suspend fun updateRefuelingEntry(entry: RefuelingEntity)
    
    @Delete
    suspend fun deleteRefuelingEntry(entry: RefuelingEntity)
    
    @Query("DELETE FROM refueling_entries WHERE id = :id")
    suspend fun deleteRefuelingEntryById(id: String)
    
    // Calculate fuel efficiency (L/100km) for full tank refuelings
    @Query("""
        SELECT 
            (r2.volumeLiters / ((r2.odometerKm - r1.odometerKm) / 100.0)) as efficiency
        FROM refueling_entries r1
        JOIN refueling_entries r2 
            ON r1.vehicleId = r2.vehicleId 
            AND r1.date < r2.date
            AND r2.isFullTank = 1
            AND r1.isFullTank = 1
        WHERE r1.vehicleId = :vehicleId
        ORDER BY r2.date DESC
        LIMIT 10
    """)
    suspend fun getRecentFuelEfficiencies(vehicleId: String): List<Double>
}

data class RefuelingSummaryResult(
    val totalRefuelings: Int,
    val totalVolume: Double,
    val totalCost: Double,
    val avgPricePerLiter: Double,
    val avgVolumePerRefueling: Double,
    val lastRefuelingDate: Long?
)

