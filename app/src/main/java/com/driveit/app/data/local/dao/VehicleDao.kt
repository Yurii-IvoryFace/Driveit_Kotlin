package com.driveit.app.data.local.dao

import androidx.room.*
import com.driveit.app.data.local.entities.VehicleEntity
import com.driveit.app.data.local.entities.VehicleStatEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface VehicleDao {
    @Query("SELECT * FROM vehicles ORDER BY isPrimary DESC, updatedAt DESC")
    fun getAllVehicles(): Flow<List<VehicleEntity>>
    
    @Query("SELECT * FROM vehicles ORDER BY isPrimary DESC, updatedAt DESC")
    suspend fun getVehicles(): List<VehicleEntity>
    
    @Query("SELECT * FROM vehicles WHERE id = :id")
    suspend fun getVehicleById(id: String): VehicleEntity?
    
    @Query("SELECT * FROM vehicles WHERE id = :id")
    fun watchVehicleById(id: String): Flow<VehicleEntity?>
    
    @Query("SELECT * FROM vehicles WHERE isPrimary = 1 LIMIT 1")
    suspend fun getPrimaryVehicle(): VehicleEntity?
    
    @Query("SELECT * FROM vehicles WHERE isPrimary = 1 LIMIT 1")
    fun watchPrimaryVehicle(): Flow<VehicleEntity?>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVehicle(vehicle: VehicleEntity)
    
    @Update
    suspend fun updateVehicle(vehicle: VehicleEntity)
    
    @Delete
    suspend fun deleteVehicle(vehicle: VehicleEntity)
    
    @Query("DELETE FROM vehicles WHERE id = :id")
    suspend fun deleteVehicleById(id: String)
    
    @Transaction
    suspend fun setPrimaryVehicle(vehicleId: String) {
        clearAllPrimaryFlags()
        setPrimaryFlag(vehicleId)
    }
    
    @Query("UPDATE vehicles SET isPrimary = 0")
    suspend fun clearAllPrimaryFlags()
    
    @Query("UPDATE vehicles SET isPrimary = 1 WHERE id = :vehicleId")
    suspend fun setPrimaryFlag(vehicleId: String)
    
    // Vehicle Stats
    @Query("SELECT * FROM vehicle_stats WHERE vehicleId = :vehicleId ORDER BY createdAt DESC")
    suspend fun getVehicleStats(vehicleId: String): List<VehicleStatEntity>
    
    @Query("SELECT * FROM vehicle_stats WHERE vehicleId = :vehicleId ORDER BY createdAt DESC")
    fun watchVehicleStats(vehicleId: String): Flow<List<VehicleStatEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVehicleStat(stat: VehicleStatEntity)
    
    @Update
    suspend fun updateVehicleStat(stat: VehicleStatEntity)
    
    @Query("DELETE FROM vehicle_stats WHERE id = :statId")
    suspend fun deleteVehicleStat(statId: String)
    
    // Get vehicles with transaction counts
    @Query("""
        SELECT v.*, COUNT(t.id) as transactionCount, MAX(t.date) as lastTransactionDate
        FROM vehicles v
        LEFT JOIN transactions t ON v.id = t.vehicleId
        GROUP BY v.id
        ORDER BY v.isPrimary DESC, v.updatedAt DESC
    """)
    fun getVehiclesWithStats(): Flow<List<VehicleWithStatsResult>>
}

data class VehicleWithStatsResult(
    @Embedded val vehicle: VehicleEntity,
    val transactionCount: Int,
    val lastTransactionDate: Long?
)

