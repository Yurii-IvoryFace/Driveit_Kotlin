package com.driveit.app.domain.entities

import java.time.LocalDateTime

data class RefuelingEntry(
    val id: String,
    val vehicleId: String,
    val date: LocalDateTime,
    val volumeLiters: Double,
    val pricePerLiter: Double,
    val totalAmount: Double,
    val currency: String,
    val odometerKm: Int,
    val fuelType: FuelType,
    val isFullTank: Boolean,
    val gasStation: String? = null,
    val notes: String? = null,
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)

data class RefuelingSummary(
    val totalRefuelings: Int,
    val totalVolume: Double,
    val totalCost: Double,
    val averagePricePerLiter: Double,
    val averageVolumePerRefueling: Double,
    val lastRefuelingDate: LocalDateTime?
)

