package com.driveit.app.domain.entities

import java.time.LocalDateTime

data class Transaction(
    val id: String,
    val vehicleId: String,
    val type: TransactionType,
    val date: LocalDateTime,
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
    val createdAt: LocalDateTime,
    val updatedAt: LocalDateTime
)

