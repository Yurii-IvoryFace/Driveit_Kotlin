package com.driveit.app.data.local.dao

import androidx.room.*
import com.driveit.app.data.local.entities.TransactionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {
    @Query("SELECT * FROM transactions ORDER BY date DESC")
    fun getAllTransactions(): Flow<List<TransactionEntity>>
    
    @Query("SELECT * FROM transactions ORDER BY date DESC")
    suspend fun getTransactions(): List<TransactionEntity>
    
    @Query("SELECT * FROM transactions WHERE id = :id")
    suspend fun getTransactionById(id: String): TransactionEntity?
    
    @Query("SELECT * FROM transactions WHERE vehicleId = :vehicleId ORDER BY date DESC")
    suspend fun getTransactionsByVehicle(vehicleId: String): List<TransactionEntity>
    
    @Query("SELECT * FROM transactions WHERE vehicleId = :vehicleId ORDER BY date DESC")
    fun watchTransactionsByVehicle(vehicleId: String): Flow<List<TransactionEntity>>
    
    @Query("SELECT * FROM transactions WHERE type = :type ORDER BY date DESC")
    suspend fun getTransactionsByType(type: String): List<TransactionEntity>
    
    @Query("""
        SELECT * FROM transactions 
        WHERE date BETWEEN :startDate AND :endDate 
        ORDER BY date DESC
    """)
    suspend fun getTransactionsByDateRange(startDate: Long, endDate: Long): List<TransactionEntity>
    
    @Query("""
        SELECT * FROM transactions 
        WHERE vehicleId = :vehicleId AND date BETWEEN :startDate AND :endDate 
        ORDER BY date DESC
    """)
    suspend fun getTransactionsByVehicleAndDateRange(
        vehicleId: String,
        startDate: Long,
        endDate: Long
    ): List<TransactionEntity>
    
    @Query("SELECT * FROM transactions ORDER BY date DESC LIMIT :limit")
    suspend fun getRecentTransactions(limit: Int): List<TransactionEntity>
    
    @Query("""
        SELECT COALESCE(SUM(amount), 0) 
        FROM transactions 
        WHERE vehicleId = :vehicleId
    """)
    suspend fun getTotalCostByVehicle(vehicleId: String): Double
    
    @Query("""
        SELECT COALESCE(SUM(amount), 0) 
        FROM transactions 
        WHERE vehicleId = :vehicleId AND type = :type
    """)
    suspend fun getTotalCostByType(vehicleId: String, type: String): Double
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: TransactionEntity)
    
    @Update
    suspend fun updateTransaction(transaction: TransactionEntity)
    
    @Delete
    suspend fun deleteTransaction(transaction: TransactionEntity)
    
    @Query("DELETE FROM transactions WHERE id = :id")
    suspend fun deleteTransactionById(id: String)
}

