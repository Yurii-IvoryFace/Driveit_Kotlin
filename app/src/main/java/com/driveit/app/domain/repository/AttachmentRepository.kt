package com.driveit.app.domain.repository

import com.driveit.app.domain.entities.Attachment
import kotlinx.coroutines.flow.Flow

interface AttachmentRepository {
    suspend fun getAttachments(): List<Attachment>
    suspend fun getAttachment(id: String): Attachment?
    suspend fun addAttachment(attachment: Attachment)
    suspend fun updateAttachment(attachment: Attachment)
    suspend fun deleteAttachment(id: String)
    
    suspend fun getAttachmentsByTransaction(transactionId: String): List<Attachment>
    suspend fun getAttachmentsByVehicle(vehicleId: String): List<Attachment>
    
    fun watchAttachmentsByTransaction(transactionId: String): Flow<List<Attachment>>
    fun watchAttachmentsByVehicle(vehicleId: String): Flow<List<Attachment>>
}

