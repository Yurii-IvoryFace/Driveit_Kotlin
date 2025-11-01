package com.driveit.app.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.driveit.app.domain.entities.RefuelingEntry
import com.driveit.app.domain.entities.RefuelingSummary
import com.driveit.app.domain.repository.RefuelingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RefuelingViewModel @Inject constructor(
    private val refuelingRepository: RefuelingRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<RefuelingUiState>(RefuelingUiState.Loading)
    val uiState: StateFlow<RefuelingUiState> = _uiState.asStateFlow()
    
    private val _selectedVehicleId = MutableStateFlow<String?>(null)
    val selectedVehicleId: StateFlow<String?> = _selectedVehicleId.asStateFlow()
    
    val allRefuelings = refuelingRepository.watchRefuelingEntries()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    fun loadRefuelings() {
        viewModelScope.launch {
            _uiState.value = RefuelingUiState.Loading
            try {
                refuelingRepository.watchRefuelingEntries().collect { entries ->
                    _uiState.value = RefuelingUiState.Success(entries)
                }
            } catch (e: Exception) {
                _uiState.value = RefuelingUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
    
    fun loadRefuelingsByVehicle(vehicleId: String) {
        viewModelScope.launch {
            _selectedVehicleId.value = vehicleId
            try {
                refuelingRepository.watchRefuelingEntriesByVehicle(vehicleId).collect { entries ->
                    _uiState.value = RefuelingUiState.Success(entries)
                }
            } catch (e: Exception) {
                _uiState.value = RefuelingUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
    
    fun addRefueling(entry: RefuelingEntry) {
        viewModelScope.launch {
            try {
                refuelingRepository.addRefuelingEntry(entry)
                _uiState.value = RefuelingUiState.OperationSuccess("Заправку додано")
            } catch (e: Exception) {
                _uiState.value = RefuelingUiState.Error(e.message ?: "Помилка")
            }
        }
    }
    
    fun updateRefueling(entry: RefuelingEntry) {
        viewModelScope.launch {
            try {
                refuelingRepository.updateRefuelingEntry(entry)
                _uiState.value = RefuelingUiState.OperationSuccess("Заправку оновлено")
            } catch (e: Exception) {
                _uiState.value = RefuelingUiState.Error(e.message ?: "Помилка")
            }
        }
    }
    
    fun deleteRefueling(id: String) {
        viewModelScope.launch {
            try {
                refuelingRepository.deleteRefuelingEntry(id)
                _uiState.value = RefuelingUiState.OperationSuccess("Заправку видалено")
            } catch (e: Exception) {
                _uiState.value = RefuelingUiState.Error(e.message ?: "Помилка")
            }
        }
    }
    
    suspend fun getRefuelingSummary(vehicleId: String): RefuelingSummary {
        return refuelingRepository.getRefuelingSummary(vehicleId)
    }
    
    suspend fun calculateFuelEfficiency(vehicleId: String): Double? {
        return refuelingRepository.calculateFuelEfficiency(vehicleId)
    }
}

sealed class RefuelingUiState {
    object Loading : RefuelingUiState()
    data class Success(val refuelings: List<RefuelingEntry>) : RefuelingUiState()
    data class Error(val message: String) : RefuelingUiState()
    data class OperationSuccess(val message: String) : RefuelingUiState()
}

