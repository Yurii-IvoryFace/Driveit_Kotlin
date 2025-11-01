package com.driveit.app.data.local.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.driveit.app.domain.entities.VehicleStat
import com.driveit.app.domain.entities.VehicleStatType
import java.time.LocalDateTime

@Entity(
    tableName = "vehicle_stats",
    foreignKeys = [
        ForeignKey(
            entity = VehicleEntity::class,
            parentColumns = ["id"],
            childColumns = ["vehicleId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("vehicleId")]
)
data class VehicleStatEntity(
    @PrimaryKey
    val id: String,
    val vehicleId: String,
    val type: String,
    val value: String,
    val unit: String? = null,
    val notes: String? = null,
    val createdAt: Long
)

fun VehicleStatEntity.toDomain(): VehicleStat {
    return VehicleStat(
        id = id,
        vehicleId = vehicleId,
        type = VehicleStatType.valueOf(type),
        value = value,
        unit = unit,
        notes = notes,
        createdAt = LocalDateTime.ofEpochSecond(createdAt, 0, java.time.ZoneOffset.UTC)
    )
}

fun VehicleStat.toEntity(): VehicleStatEntity {
    return VehicleStatEntity(
        id = id,
        vehicleId = vehicleId,
        type = type.name,
        value = value,
        unit = unit,
        notes = notes,
        createdAt = createdAt.toEpochSecond(java.time.ZoneOffset.UTC)
    )
}

