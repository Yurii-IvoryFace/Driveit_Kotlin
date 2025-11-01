package com.driveit.app.data.local.dao

import androidx.room.*
import com.driveit.app.data.local.entities.AttachmentEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AttachmentDao {
    @Query("SELECT * FROM attachments ORDER BY createdAt DESC")
    suspend fun getAllAttachments(): List<AttachmentEntity>
    
    @Query("SELECT * FROM attachments WHERE id = :id")
    suspend fun getAttachmentById(id: String): AttachmentEntity?
    
    @Query("SELECT * FROM attachments WHERE transactionId = :transactionId ORDER BY createdAt DESC")
    suspend fun getAttachmentsByTransaction(transactionId: String): List<AttachmentEntity>
    
    @Query("SELECT * FROM attachments WHERE transactionId = :transactionId ORDER BY createdAt DESC")
    fun watchAttachmentsByTransaction(transactionId: String): Flow<List<AttachmentEntity>>
    
    @Query("SELECT * FROM attachments WHERE vehicleId = :vehicleId ORDER BY createdAt DESC")
    suspend fun getAttachmentsByVehicle(vehicleId: String): List<AttachmentEntity>
    
    @Query("SELECT * FROM attachments WHERE vehicleId = :vehicleId ORDER BY createdAt DESC")
    fun watchAttachmentsByVehicle(vehicleId: String): Flow<List<AttachmentEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAttachment(attachment: AttachmentEntity)
    
    @Update
    suspend fun updateAttachment(attachment: AttachmentEntity)
    
    @Delete
    suspend fun deleteAttachment(attachment: AttachmentEntity)
    
    @Query("DELETE FROM attachments WHERE id = :id")
    suspend fun deleteAttachmentById(id: String)
}

