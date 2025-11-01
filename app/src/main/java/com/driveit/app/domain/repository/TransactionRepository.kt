package com.driveit.app.domain.repository

import com.driveit.app.domain.entities.Transaction
import com.driveit.app.domain.entities.TransactionType
import kotlinx.coroutines.flow.Flow
import java.time.LocalDateTime

interface TransactionRepository {
    // CRUD operations
    suspend fun getTransactions(): List<Transaction>
    suspend fun getTransaction(id: String): Transaction?
    suspend fun addTransaction(transaction: Transaction)
    suspend fun updateTransaction(transaction: Transaction)
    suspend fun deleteTransaction(id: String)
    fun watchTransactions(): Flow<List<Transaction>>
    
    // Filtering
    suspend fun getTransactionsByVehicle(vehicleId: String): List<Transaction>
    suspend fun getTransactionsByType(type: TransactionType): List<Transaction>
    suspend fun getTransactionsByDateRange(
        startDate: LocalDateTime,
        endDate: LocalDateTime
    ): List<Transaction>
    suspend fun getTransactionsByVehicleAndDateRange(
        vehicleId: String,
        startDate: LocalDateTime,
        endDate: LocalDateTime
    ): List<Transaction>
    
    // Statistics
    suspend fun getTotalCostByVehicle(vehicleId: String): Double
    suspend fun getTotalCostByType(vehicleId: String, type: TransactionType): Double
    suspend fun getRecentTransactions(limit: Int): List<Transaction>
    fun watchTransactionsByVehicle(vehicleId: String): Flow<List<Transaction>>
}

