package com.driveit.app.domain.entities

import java.time.LocalDateTime

data class VehicleStat(
    val id: String,
    val vehicleId: String,
    val type: VehicleStatType,
    val value: String,
    val unit: String? = null,
    val notes: String? = null,
    val createdAt: LocalDateTime
)

enum class VehicleStatType(val displayName: String, val defaultUnit: String) {
    ODOMETER("Одометр", "км"),
    LAST_SERVICE("Останнє ТО", ""),
    NEXT_SERVICE("Наступне ТО", ""),
    INSURANCE_EXPIRY("Закінчення страхування", ""),
    REGISTRATION_EXPIRY("Закінчення реєстрації", ""),
    PURCHASE_DATE("Дата покупки", ""),
    SALE_DATE("Дата продажу", ""),
    CUSTOM("Користувацьке", "")
}

