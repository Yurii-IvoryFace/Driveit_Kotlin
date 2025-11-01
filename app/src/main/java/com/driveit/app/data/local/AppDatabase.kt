package com.driveit.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.driveit.app.data.local.dao.*
import com.driveit.app.data.local.entities.*

@Database(
    entities = [
        VehicleEntity::class,
        TransactionEntity::class,
        RefuelingEntity::class,
        AttachmentEntity::class,
        VehicleStatEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun vehicleDao(): VehicleDao
    abstract fun transactionDao(): TransactionDao
    abstract fun refuelingDao(): RefuelingDao
    abstract fun attachmentDao(): AttachmentDao
    
    companion object {
        const val DATABASE_NAME = "driveit_database"
    }
}

