package com.driveit.app.data.repository

import com.driveit.app.data.local.dao.AttachmentDao
import com.driveit.app.data.local.entities.toDomain
import com.driveit.app.data.local.entities.toEntity
import com.driveit.app.domain.entities.Attachment
import com.driveit.app.domain.repository.AttachmentRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AttachmentRepositoryImpl @Inject constructor(
    private val attachmentDao: AttachmentDao
) : AttachmentRepository {
    
    override suspend fun getAttachments(): List<Attachment> {
        return attachmentDao.getAllAttachments().map { it.toDomain() }
    }
    
    override suspend fun getAttachment(id: String): Attachment? {
        return attachmentDao.getAttachmentById(id)?.toDomain()
    }
    
    override suspend fun addAttachment(attachment: Attachment) {
        attachmentDao.insertAttachment(attachment.toEntity())
    }
    
    override suspend fun updateAttachment(attachment: Attachment) {
        attachmentDao.updateAttachment(attachment.toEntity())
    }
    
    override suspend fun deleteAttachment(id: String) {
        attachmentDao.deleteAttachmentById(id)
    }
    
    override suspend fun getAttachmentsByTransaction(transactionId: String): List<Attachment> {
        return attachmentDao.getAttachmentsByTransaction(transactionId).map { it.toDomain() }
    }
    
    override suspend fun getAttachmentsByVehicle(vehicleId: String): List<Attachment> {
        return attachmentDao.getAttachmentsByVehicle(vehicleId).map { it.toDomain() }
    }
    
    override fun watchAttachmentsByTransaction(transactionId: String): Flow<List<Attachment>> {
        return attachmentDao.watchAttachmentsByTransaction(transactionId).map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override fun watchAttachmentsByVehicle(vehicleId: String): Flow<List<Attachment>> {
        return attachmentDao.watchAttachmentsByVehicle(vehicleId).map { entities ->
            entities.map { it.toDomain() }
        }
    }
}

