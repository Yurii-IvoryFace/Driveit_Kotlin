package com.driveit.app.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.driveit.app.domain.entities.Transaction
import com.driveit.app.domain.entities.TransactionType
import com.driveit.app.domain.repository.TransactionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import javax.inject.Inject

@HiltViewModel
class TransactionViewModel @Inject constructor(
    private val transactionRepository: TransactionRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow<TransactionUiState>(TransactionUiState.Loading)
    val uiState: StateFlow<TransactionUiState> = _uiState.asStateFlow()
    
    private val _selectedVehicleId = MutableStateFlow<String?>(null)
    val selectedVehicleId: StateFlow<String?> = _selectedVehicleId.asStateFlow()
    
    val allTransactions = transactionRepository.watchTransactions()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    
    init {
        loadTransactions()
    }
    
    fun loadTransactions() {
        viewModelScope.launch {
            _uiState.value = TransactionUiState.Loading
            try {
                transactionRepository.watchTransactions().collect { transactions ->
                    _uiState.value = TransactionUiState.Success(transactions)
                }
            } catch (e: Exception) {
                _uiState.value = TransactionUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
    
    fun loadTransactionsByVehicle(vehicleId: String) {
        viewModelScope.launch {
            _selectedVehicleId.value = vehicleId
            try {
                transactionRepository.watchTransactionsByVehicle(vehicleId).collect { transactions ->
                    _uiState.value = TransactionUiState.Success(transactions)
                }
            } catch (e: Exception) {
                _uiState.value = TransactionUiState.Error(e.message ?: "Unknown error")
            }
        }
    }
    
    fun addTransaction(transaction: Transaction) {
        viewModelScope.launch {
            try {
                transactionRepository.addTransaction(transaction)
                _uiState.value = TransactionUiState.OperationSuccess("Транзакцію додано")
            } catch (e: Exception) {
                _uiState.value = TransactionUiState.Error(e.message ?: "Помилка")
            }
        }
    }
    
    fun updateTransaction(transaction: Transaction) {
        viewModelScope.launch {
            try {
                transactionRepository.updateTransaction(transaction)
                _uiState.value = TransactionUiState.OperationSuccess("Транзакцію оновлено")
            } catch (e: Exception) {
                _uiState.value = TransactionUiState.Error(e.message ?: "Помилка")
            }
        }
    }
    
    fun deleteTransaction(id: String) {
        viewModelScope.launch {
            try {
                transactionRepository.deleteTransaction(id)
                _uiState.value = TransactionUiState.OperationSuccess("Транзакцію видалено")
            } catch (e: Exception) {
                _uiState.value = TransactionUiState.Error(e.message ?: "Помилка")
            }
        }
    }
    
    suspend fun getRecentTransactions(limit: Int = 5): List<Transaction> {
        return transactionRepository.getRecentTransactions(limit)
    }
}

sealed class TransactionUiState {
    object Loading : TransactionUiState()
    data class Success(val transactions: List<Transaction>) : TransactionUiState()
    data class Error(val message: String) : TransactionUiState()
    data class OperationSuccess(val message: String) : TransactionUiState()
}

