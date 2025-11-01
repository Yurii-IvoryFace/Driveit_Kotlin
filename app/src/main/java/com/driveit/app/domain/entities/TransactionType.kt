package com.driveit.app.domain.entities

enum class TransactionType(val displayName: String) {
    REFUELING("Заправка"),
    MAINTENANCE("Техобслуговування"),
    INSURANCE("Страхування"),
    PARKING("Парковка"),
    TOLL("Дорожній збір"),
    CAR_WASH("Мийка"),
    OTHER("Інше")
}

