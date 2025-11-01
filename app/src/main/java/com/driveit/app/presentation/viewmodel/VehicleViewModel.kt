package com.driveit.app.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.driveit.app.domain.entities.Vehicle
import com.driveit.app.domain.entities.VehicleWithStats
import com.driveit.app.domain.repository.VehicleRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class VehicleViewModel @Inject constructor(
    private val vehicleRepository: VehicleRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<VehicleUiState>(VehicleUiState.Loading)
    val uiState: StateFlow<VehicleUiState> = _uiState.asStateFlow()
    
    val vehiclesWithStats = vehicleRepository.watchVehiclesWithStats()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    val primaryVehicle = vehicleRepository.watchPrimaryVehicle()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )
    
    init {
        loadVehicles()
    }
    
    fun loadVehicles() {
        viewModelScope.launch {
            _uiState.value = VehicleUiState.Loading
            try {
                vehicleRepository.watchVehicles().collect { vehicles ->
                    _uiState.value = VehicleUiState.Success(vehicles)
                }
            } catch (e: Exception) {
                _uiState.value = VehicleUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
    
    fun saveVehicle(vehicle: Vehicle) {
        viewModelScope.launch {
            try {
                vehicleRepository.saveVehicle(vehicle)
                _uiState.value = VehicleUiState.OperationSuccess("Автомобіль збережено")
            } catch (e: Exception) {
                _uiState.value = VehicleUiState.Error(e.message ?: "Помилка збереження")
            }
        }
    }
    
    fun deleteVehicle(id: String) {
        viewModelScope.launch {
            try {
                vehicleRepository.deleteVehicle(id)
                _uiState.value = VehicleUiState.OperationSuccess("Автомобіль видалено")
            } catch (e: Exception) {
                _uiState.value = VehicleUiState.Error(e.message ?: "Помилка видалення")
            }
        }
    }
    
    fun setPrimaryVehicle(id: String) {
        viewModelScope.launch {
            try {
                vehicleRepository.setPrimaryVehicle(id)
                _uiState.value = VehicleUiState.OperationSuccess("Основний автомобіль встановлено")
            } catch (e: Exception) {
                _uiState.value = VehicleUiState.Error(e.message ?: "Помилка")
            }
        }
    }
}

sealed class VehicleUiState {
    object Loading : VehicleUiState()
    data class Success(val vehicles: List<Vehicle>) : VehicleUiState()
    data class Error(val message: String) : VehicleUiState()
    data class OperationSuccess(val message: String) : VehicleUiState()
}

