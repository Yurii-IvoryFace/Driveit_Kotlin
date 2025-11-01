package com.driveit.app.data.local.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.driveit.app.domain.entities.FuelType
import com.driveit.app.domain.entities.RefuelingEntry
import java.time.LocalDateTime

@Entity(
    tableName = "refueling_entries",
    foreignKeys = [
        ForeignKey(
            entity = VehicleEntity::class,
            parentColumns = ["id"],
            childColumns = ["vehicleId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("vehicleId"), Index("date"), Index("odometerKm")]
)
data class RefuelingEntity(
    @PrimaryKey
    val id: String,
    val vehicleId: String,
    val date: Long,
    val volumeLiters: Double,
    val pricePerLiter: Double,
    val totalAmount: Double,
    val currency: String,
    val odometerKm: Int,
    val fuelType: String,
    val isFullTank: Boolean,
    val gasStation: String? = null,
    val notes: String? = null,
    val createdAt: Long,
    val updatedAt: Long
)

fun RefuelingEntity.toDomain(): RefuelingEntry {
    return RefuelingEntry(
        id = id,
        vehicleId = vehicleId,
        date = LocalDateTime.ofEpochSecond(date, 0, java.time.ZoneOffset.UTC),
        volumeLiters = volumeLiters,
        pricePerLiter = pricePerLiter,
        totalAmount = totalAmount,
        currency = currency,
        odometerKm = odometerKm,
        fuelType = FuelType.valueOf(fuelType),
        isFullTank = isFullTank,
        gasStation = gasStation,
        notes = notes,
        createdAt = LocalDateTime.ofEpochSecond(createdAt, 0, java.time.ZoneOffset.UTC),
        updatedAt = LocalDateTime.ofEpochSecond(updatedAt, 0, java.time.ZoneOffset.UTC)
    )
}

fun RefuelingEntry.toEntity(): RefuelingEntity {
    return RefuelingEntity(
        id = id,
        vehicleId = vehicleId,
        date = date.toEpochSecond(java.time.ZoneOffset.UTC),
        volumeLiters = volumeLiters,
        pricePerLiter = pricePerLiter,
        totalAmount = totalAmount,
        currency = currency,
        odometerKm = odometerKm,
        fuelType = fuelType.name,
        isFullTank = isFullTank,
        gasStation = gasStation,
        notes = notes,
        createdAt = createdAt.toEpochSecond(java.time.ZoneOffset.UTC),
        updatedAt = updatedAt.toEpochSecond(java.time.ZoneOffset.UTC)
    )
}

