package com.driveit.app.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.driveit.app.domain.entities.Attachment
import java.time.LocalDateTime

@Entity(tableName = "attachments")
data class AttachmentEntity(
    @PrimaryKey
    val id: String,
    val transactionId: String? = null,
    val vehicleId: String? = null,
    val type: String,
    val name: String,
    val filePath: String,
    val fileSizeBytes: Int? = null,
    val mimeType: String? = null,
    val createdAt: Long
)

fun AttachmentEntity.toDomain(): Attachment {
    return Attachment(
        id = id,
        transactionId = transactionId,
        vehicleId = vehicleId,
        type = type,
        name = name,
        filePath = filePath,
        fileSizeBytes = fileSizeBytes,
        mimeType = mimeType,
        createdAt = LocalDateTime.ofEpochSecond(createdAt, 0, java.time.ZoneOffset.UTC)
    )
}

fun Attachment.toEntity(): AttachmentEntity {
    return AttachmentEntity(
        id = id,
        transactionId = transactionId,
        vehicleId = vehicleId,
        type = type,
        name = name,
        filePath = filePath,
        fileSizeBytes = fileSizeBytes,
        mimeType = mimeType,
        createdAt = createdAt.toEpochSecond(java.time.ZoneOffset.UTC)
    )
}

