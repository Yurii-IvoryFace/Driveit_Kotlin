package com.driveit.app.di

import com.driveit.app.data.repository.*
import com.driveit.app.domain.repository.*
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    
    @Binds
    @Singleton
    abstract fun bindVehicleRepository(
        impl: VehicleRepositoryImpl
    ): VehicleRepository
    
    @Binds
    @Singleton
    abstract fun bindTransactionRepository(
        impl: TransactionRepositoryImpl
    ): TransactionRepository
    
    @Binds
    @Singleton
    abstract fun bindRefuelingRepository(
        impl: RefuelingRepositoryImpl
    ): RefuelingRepository
    
    @Binds
    @Singleton
    abstract fun bindAttachmentRepository(
        impl: AttachmentRepositoryImpl
    ): AttachmentRepository
}

