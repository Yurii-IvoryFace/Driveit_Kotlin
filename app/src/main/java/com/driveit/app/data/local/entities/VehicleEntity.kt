package com.driveit.app.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.driveit.app.domain.entities.Vehicle
import java.time.LocalDateTime

@Entity(tableName = "vehicles")
data class VehicleEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val make: String,
    val model: String,
    val year: Int,
    val vin: String? = null,
    val licensePlate: String? = null,
    val photoUrl: String? = null,
    val isPrimary: Boolean = false,
    val fuelType: String? = null,
    val odometerKm: Int? = null,
    val purchaseDate: Long? = null,
    val purchasePrice: Double? = null,
    val purchaseOdometerKm: Int? = null,
    val notes: String? = null,
    val createdAt: Long,
    val updatedAt: Long
)

fun VehicleEntity.toDomain(): Vehicle {
    return Vehicle(
        id = id,
        name = name,
        make = make,
        model = model,
        year = year,
        vin = vin,
        licensePlate = licensePlate,
        photoUrl = photoUrl,
        isPrimary = isPrimary,
        fuelType = fuelType,
        odometerKm = odometerKm,
        purchaseDate = purchaseDate?.let { LocalDateTime.ofEpochSecond(it, 0, java.time.ZoneOffset.UTC) },
        purchasePrice = purchasePrice,
        purchaseOdometerKm = purchaseOdometerKm,
        notes = notes,
        createdAt = LocalDateTime.ofEpochSecond(createdAt, 0, java.time.ZoneOffset.UTC),
        updatedAt = LocalDateTime.ofEpochSecond(updatedAt, 0, java.time.ZoneOffset.UTC)
    )
}

fun Vehicle.toEntity(): VehicleEntity {
    return VehicleEntity(
        id = id,
        name = name,
        make = make,
        model = model,
        year = year,
        vin = vin,
        licensePlate = licensePlate,
        photoUrl = photoUrl,
        isPrimary = isPrimary,
        fuelType = fuelType,
        odometerKm = odometerKm,
        purchaseDate = purchaseDate?.toEpochSecond(java.time.ZoneOffset.UTC),
        purchasePrice = purchasePrice,
        purchaseOdometerKm = purchaseOdometerKm,
        notes = notes,
        createdAt = createdAt.toEpochSecond(java.time.ZoneOffset.UTC),
        updatedAt = updatedAt.toEpochSecond(java.time.ZoneOffset.UTC)
    )
}

