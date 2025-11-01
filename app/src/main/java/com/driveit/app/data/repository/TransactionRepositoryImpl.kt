package com.driveit.app.data.repository

import com.driveit.app.data.local.dao.TransactionDao
import com.driveit.app.data.local.entities.toDomain
import com.driveit.app.data.local.entities.toEntity
import com.driveit.app.domain.entities.Transaction
import com.driveit.app.domain.entities.TransactionType
import com.driveit.app.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDateTime
import javax.inject.Inject

class TransactionRepositoryImpl @Inject constructor(
    private val transactionDao: TransactionDao
) : TransactionRepository {
    
    override suspend fun getTransactions(): List<Transaction> {
        return transactionDao.getTransactions().map { it.toDomain() }
    }
    
    override suspend fun getTransaction(id: String): Transaction? {
        return transactionDao.getTransactionById(id)?.toDomain()
    }
    
    override suspend fun addTransaction(transaction: Transaction) {
        transactionDao.insertTransaction(transaction.toEntity())
    }
    
    override suspend fun updateTransaction(transaction: Transaction) {
        transactionDao.updateTransaction(transaction.toEntity())
    }
    
    override suspend fun deleteTransaction(id: String) {
        transactionDao.deleteTransactionById(id)
    }
    
    override fun watchTransactions(): Flow<List<Transaction>> {
        return transactionDao.getAllTransactions().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override suspend fun getTransactionsByVehicle(vehicleId: String): List<Transaction> {
        return transactionDao.getTransactionsByVehicle(vehicleId).map { it.toDomain() }
    }
    
    override suspend fun getTransactionsByType(type: TransactionType): List<Transaction> {
        return transactionDao.getTransactionsByType(type.name).map { it.toDomain() }
    }
    
    override suspend fun getTransactionsByDateRange(
        startDate: LocalDateTime,
        endDate: LocalDateTime
    ): List<Transaction> {
        val startEpoch = startDate.toEpochSecond(java.time.ZoneOffset.UTC)
        val endEpoch = endDate.toEpochSecond(java.time.ZoneOffset.UTC)
        return transactionDao.getTransactionsByDateRange(startEpoch, endEpoch)
            .map { it.toDomain() }
    }
    
    override suspend fun getTransactionsByVehicleAndDateRange(
        vehicleId: String,
        startDate: LocalDateTime,
        endDate: LocalDateTime
    ): List<Transaction> {
        val startEpoch = startDate.toEpochSecond(java.time.ZoneOffset.UTC)
        val endEpoch = endDate.toEpochSecond(java.time.ZoneOffset.UTC)
        return transactionDao.getTransactionsByVehicleAndDateRange(vehicleId, startEpoch, endEpoch)
            .map { it.toDomain() }
    }
    
    override suspend fun getTotalCostByVehicle(vehicleId: String): Double {
        return transactionDao.getTotalCostByVehicle(vehicleId)
    }
    
    override suspend fun getTotalCostByType(vehicleId: String, type: TransactionType): Double {
        return transactionDao.getTotalCostByType(vehicleId, type.name)
    }
    
    override suspend fun getRecentTransactions(limit: Int): List<Transaction> {
        return transactionDao.getRecentTransactions(limit).map { it.toDomain() }
    }
    
    override fun watchTransactionsByVehicle(vehicleId: String): Flow<List<Transaction>> {
        return transactionDao.watchTransactionsByVehicle(vehicleId).map { entities ->
            entities.map { it.toDomain() }
        }
    }
}

