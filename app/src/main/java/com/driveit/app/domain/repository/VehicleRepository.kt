package com.driveit.app.domain.repository

import com.driveit.app.domain.entities.Vehicle
import com.driveit.app.domain.entities.VehicleDocument
import com.driveit.app.domain.entities.VehiclePhoto
import com.driveit.app.domain.entities.VehicleStat
import com.driveit.app.domain.entities.VehicleWithStats
import kotlinx.coroutines.flow.Flow

interface VehicleRepository {
    // Vehicle CRUD
    suspend fun getVehicles(): List<Vehicle>
    suspend fun getVehicle(id: String): Vehicle?
    suspend fun saveVehicle(vehicle: Vehicle)
    suspend fun deleteVehicle(id: String)
    fun watchVehicles(): Flow<List<Vehicle>>
    
    // Primary vehicle
    suspend fun setPrimaryVehicle(id: String)
    suspend fun getPrimaryVehicle(): Vehicle?
    fun watchPrimaryVehicle(): Flow<Vehicle?>
    
    // Vehicle with stats
    fun watchVehiclesWithStats(): Flow<List<VehicleWithStats>>
    
    // Vehicle Stats
    suspend fun addVehicleStat(stat: VehicleStat)
    suspend fun updateVehicleStat(stat: VehicleStat)
    suspend fun deleteVehicleStat(statId: String)
    suspend fun getVehicleStats(vehicleId: String): List<VehicleStat>
    fun watchVehicleStats(vehicleId: String): Flow<List<VehicleStat>>
    
    // Vehicle Photos
    suspend fun addVehiclePhoto(photo: VehiclePhoto)
    suspend fun updateVehiclePhoto(photo: VehiclePhoto)
    suspend fun deleteVehiclePhoto(photoId: String)
    suspend fun getVehiclePhotos(vehicleId: String): List<VehiclePhoto>
    fun watchVehiclePhotos(vehicleId: String): Flow<List<VehiclePhoto>>
    
    // Vehicle Documents
    suspend fun addVehicleDocument(document: VehicleDocument)
    suspend fun updateVehicleDocument(document: VehicleDocument)
    suspend fun deleteVehicleDocument(documentId: String)
    suspend fun getVehicleDocuments(vehicleId: String): List<VehicleDocument>
    fun watchVehicleDocuments(vehicleId: String): Flow<List<VehicleDocument>>
}

