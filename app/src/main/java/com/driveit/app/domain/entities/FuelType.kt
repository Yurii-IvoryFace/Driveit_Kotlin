package com.driveit.app.domain.entities

enum class FuelType(
    val displayName: String,
    val unit: String,
    val icon: String
) {
    GASOLINE("Бензин", "л", "⛽"),
    DIESEL("Дизель", "л", "🛢️"),
    ELECTRIC("Електро", "кВт⋅год", "🔌"),
    HYBRID("Гібрид", "л/кВт⋅год", "🔋"),
    LPG("ГАЗ", "л", "🔥"),
    CNG("Метан", "л", "💨"),
    OTHER("Інше", "л", "⛽")
}

