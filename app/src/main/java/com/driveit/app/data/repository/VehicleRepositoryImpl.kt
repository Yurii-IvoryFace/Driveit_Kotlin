package com.driveit.app.data.repository

import com.driveit.app.data.local.dao.VehicleDao
import com.driveit.app.data.local.entities.*
import com.driveit.app.domain.entities.*
import com.driveit.app.domain.repository.VehicleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDateTime
import javax.inject.Inject

class VehicleRepositoryImpl @Inject constructor(
    private val vehicleDao: VehicleDao
) : VehicleRepository {
    
    override suspend fun getVehicles(): List<Vehicle> {
        return vehicleDao.getVehicles().map { it.toDomain() }
    }
    
    override suspend fun getVehicle(id: String): Vehicle? {
        return vehicleDao.getVehicleById(id)?.toDomain()
    }
    
    override suspend fun saveVehicle(vehicle: Vehicle) {
        vehicleDao.insertVehicle(vehicle.toEntity())
    }
    
    override suspend fun deleteVehicle(id: String) {
        vehicleDao.deleteVehicleById(id)
    }
    
    override fun watchVehicles(): Flow<List<Vehicle>> {
        return vehicleDao.getAllVehicles().map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    override suspend fun setPrimaryVehicle(id: String) {
        vehicleDao.setPrimaryVehicle(id)
    }
    
    override suspend fun getPrimaryVehicle(): Vehicle? {
        return vehicleDao.getPrimaryVehicle()?.toDomain()
    }
    
    override fun watchPrimaryVehicle(): Flow<Vehicle?> {
        return vehicleDao.watchPrimaryVehicle().map { it?.toDomain() }
    }
    
    override fun watchVehiclesWithStats(): Flow<List<VehicleWithStats>> {
        return vehicleDao.getVehiclesWithStats().map { results ->
            results.map { result ->
                VehicleWithStats(
                    vehicle = result.vehicle.toDomain(),
                    transactionCount = result.transactionCount,
                    lastTransactionDate = result.lastTransactionDate?.let { 
                        LocalDateTime.ofEpochSecond(it, 0, java.time.ZoneOffset.UTC) 
                    }
                )
            }
        }
    }
    
    // Vehicle Stats
    override suspend fun addVehicleStat(stat: VehicleStat) {
        vehicleDao.insertVehicleStat(stat.toEntity())
    }
    
    override suspend fun updateVehicleStat(stat: VehicleStat) {
        vehicleDao.updateVehicleStat(stat.toEntity())
    }
    
    override suspend fun deleteVehicleStat(statId: String) {
        vehicleDao.deleteVehicleStat(statId)
    }
    
    override suspend fun getVehicleStats(vehicleId: String): List<VehicleStat> {
        return vehicleDao.getVehicleStats(vehicleId).map { it.toDomain() }
    }
    
    override fun watchVehicleStats(vehicleId: String): Flow<List<VehicleStat>> {
        return vehicleDao.watchVehicleStats(vehicleId).map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    // Vehicle Photos - Stub implementations (you can expand these later)
    override suspend fun addVehiclePhoto(photo: VehiclePhoto) {
        // TODO: Implement photo storage
    }
    
    override suspend fun updateVehiclePhoto(photo: VehiclePhoto) {
        // TODO: Implement photo update
    }
    
    override suspend fun deleteVehiclePhoto(photoId: String) {
        // TODO: Implement photo deletion
    }
    
    override suspend fun getVehiclePhotos(vehicleId: String): List<VehiclePhoto> {
        // TODO: Implement photo retrieval
        return emptyList()
    }
    
    override fun watchVehiclePhotos(vehicleId: String): Flow<List<VehiclePhoto>> {
        // TODO: Implement photo watching
        return kotlinx.coroutines.flow.flowOf(emptyList())
    }
    
    // Vehicle Documents - Stub implementations
    override suspend fun addVehicleDocument(document: VehicleDocument) {
        // TODO: Implement document storage
    }
    
    override suspend fun updateVehicleDocument(document: VehicleDocument) {
        // TODO: Implement document update
    }
    
    override suspend fun deleteVehicleDocument(documentId: String) {
        // TODO: Implement document deletion
    }
    
    override suspend fun getVehicleDocuments(vehicleId: String): List<VehicleDocument> {
        // TODO: Implement document retrieval
        return emptyList()
    }
    
    override fun watchVehicleDocuments(vehicleId: String): Flow<List<VehicleDocument>> {
        // TODO: Implement document watching
        return kotlinx.coroutines.flow.flowOf(emptyList())
    }
}

