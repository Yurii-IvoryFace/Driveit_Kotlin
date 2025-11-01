package com.driveit.app.data.local.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.driveit.app.domain.entities.Transaction
import com.driveit.app.domain.entities.TransactionType
import java.time.LocalDateTime

@Entity(
    tableName = "transactions",
    foreignKeys = [
        ForeignKey(
            entity = VehicleEntity::class,
            parentColumns = ["id"],
            childColumns = ["vehicleId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("vehicleId"), Index("date"), Index("type")]
)
data class TransactionEntity(
    @PrimaryKey
    val id: String,
    val vehicleId: String,
    val type: String,
    val date: Long,
    val amount: Double? = null,
    val currency: String? = null,
    val odometerKm: Int? = null,
    
    // Refueling specific
    val volumeLiters: Double? = null,
    val pricePerLiter: Double? = null,
    val fuelType: String? = null,
    val isFullTank: Boolean? = null,
    
    // Service specific
    val serviceType: String? = null,
    val serviceProvider: String? = null,
    
    // Common
    val notes: String? = null,
    val createdAt: Long,
    val updatedAt: Long
)

fun TransactionEntity.toDomain(): Transaction {
    return Transaction(
        id = id,
        vehicleId = vehicleId,
        type = TransactionType.valueOf(type),
        date = LocalDateTime.ofEpochSecond(date, 0, java.time.ZoneOffset.UTC),
        amount = amount,
        currency = currency,
        odometerKm = odometerKm,
        volumeLiters = volumeLiters,
        pricePerLiter = pricePerLiter,
        fuelType = fuelType,
        isFullTank = isFullTank,
        serviceType = serviceType,
        serviceProvider = serviceProvider,
        notes = notes,
        createdAt = LocalDateTime.ofEpochSecond(createdAt, 0, java.time.ZoneOffset.UTC),
        updatedAt = LocalDateTime.ofEpochSecond(updatedAt, 0, java.time.ZoneOffset.UTC)
    )
}

fun Transaction.toEntity(): TransactionEntity {
    return TransactionEntity(
        id = id,
        vehicleId = vehicleId,
        type = type.name,
        date = date.toEpochSecond(java.time.ZoneOffset.UTC),
        amount = amount,
        currency = currency,
        odometerKm = odometerKm,
        volumeLiters = volumeLiters,
        pricePerLiter = pricePerLiter,
        fuelType = fuelType,
        isFullTank = isFullTank,
        serviceType = serviceType,
        serviceProvider = serviceProvider,
        notes = notes,
        createdAt = createdAt.toEpochSecond(java.time.ZoneOffset.UTC),
        updatedAt = updatedAt.toEpochSecond(java.time.ZoneOffset.UTC)
    )
}

