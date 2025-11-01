package com.driveit.app.domain.entities

import java.time.LocalDateTime

data class Vehicle(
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
    val purchaseDate: LocalDateTime? = null,
    val purchasePrice: Double? = null,
    val purchaseOdometerKm: Int? = null,
    val notes: String? = null,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)

data class VehiclePhoto(
    val id: String,
    val vehicleId: String,
    val name: String,
    val filePath: String,
    val url: String? = null,
    val description: String? = null,
    val fileSizeBytes: Int? = null,
    val mimeType: String? = null,
    val createdAt: LocalDateTime
)

data class VehicleDocument(
    val id: String,
    val vehicleId: String,
    val name: String,
    val filePath: String,
    val type: String? = null,
    val fileSizeBytes: Int? = null,
    val mimeType: String? = null,
    val createdAt: LocalDateTime
)

data class VehicleWithStats(
    val vehicle: Vehicle,
    val transactionCount: Int,
    val lastTransactionDate: LocalDateTime?
)

