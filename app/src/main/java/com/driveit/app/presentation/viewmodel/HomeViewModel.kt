package com.driveit.app.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.driveit.app.domain.entities.Transaction
import com.driveit.app.domain.entities.Vehicle
import com.driveit.app.domain.repository.TransactionRepository
import com.driveit.app.domain.repository.VehicleRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val vehicleRepository: VehicleRepository,
    private val transactionRepository: TransactionRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
    
    val primaryVehicle = vehicleRepository.watchPrimaryVehicle()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = null
        )
    
    private val _recentTransactions = MutableStateFlow<List<Transaction>>(emptyList())
    val recentTransactions: StateFlow<List<Transaction>> = _recentTransactions.asStateFlow()
    
    private val _totalCost = MutableStateFlow(0.0)
    val totalCost: StateFlow<Double> = _totalCost.asStateFlow()
    
    init {
        loadHomeData()
    }
    
    fun loadHomeData() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            try {
                // Load primary vehicle
                val primary = vehicleRepository.getPrimaryVehicle()
                
                if (primary == null) {
                    _uiState.value = HomeUiState.NoPrimaryVehicle
                    return@launch
                }
                
                // Load recent transactions
                val recent = transactionRepository.getRecentTransactions(5)
                _recentTransactions.value = recent
                
                // Load total cost for primary vehicle
                val cost = transactionRepository.getTotalCostByVehicle(primary.id)
                _totalCost.value = cost
                
                _uiState.value = HomeUiState.Success(
                    vehicle = primary,
                    recentTransactions = recent,
                    totalCost = cost
                )
            } catch (e: Exception) {
                _uiState.value = HomeUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
    
    fun refreshData() {
        loadHomeData()
    }
}

sealed class HomeUiState {
    object Loading : HomeUiState()
    data class Success(
        val vehicle: Vehicle,
        val recentTransactions: List<Transaction>,
        val totalCost: Double
    ) : HomeUiState()
    object NoPrimaryVehicle : HomeUiState()
    data class Error(val message: String) : HomeUiState()
}

