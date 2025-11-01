package com.driveit.app.domain.entities

import java.time.LocalDateTime

data class Attachment(
    val id: String,
    val transactionId: String? = null,
    val vehicleId: String? = null,
    val type: String,
    val name: String,
    val filePath: String,
    val fileSizeBytes: Int? = null,
    val mimeType: String? = null,
    val createdAt: LocalDateTime
)

