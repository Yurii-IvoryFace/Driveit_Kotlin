package com.driveit.app.presentation.screens.vehicles

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.driveit.app.domain.entities.Vehicle
import com.driveit.app.presentation.viewmodel.VehicleViewModel
import java.time.LocalDateTime
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VehicleFormScreen(
    vehicleId: String? = null,
    viewModel: VehicleViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var make by remember { mutableStateOf("") }
    var model by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var vin by remember { mutableStateOf("") }
    var licensePlate by remember { mutableStateOf("") }
    var odometerKm by remember { mutableStateOf("") }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (vehicleId == null) "Додати автомобіль" else "Редагувати автомобіль") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Назва *") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            
            OutlinedTextField(
                value = make,
                onValueChange = { make = it },
                label = { Text("Марка *") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                placeholder = { Text("напр. Toyota, BMW") }
            )
            
            OutlinedTextField(
                value = model,
                onValueChange = { model = it },
                label = { Text("Модель *") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                placeholder = { Text("напр. Camry, X5") }
            )
            
            OutlinedTextField(
                value = year,
                onValueChange = { if (it.all { char -> char.isDigit() } && it.length <= 4) year = it },
                label = { Text("Рік *") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                placeholder = { Text("2020") }
            )
            
            OutlinedTextField(
                value = vin,
                onValueChange = { vin = it },
                label = { Text("VIN") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            
            OutlinedTextField(
                value = licensePlate,
                onValueChange = { licensePlate = it },
                label = { Text("Номерний знак") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                placeholder = { Text("AA1234BB") }
            )
            
            OutlinedTextField(
                value = odometerKm,
                onValueChange = { if (it.all { char -> char.isDigit() }) odometerKm = it },
                label = { Text("Пробіг (км)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                placeholder = { Text("50000") }
            )
            
            Button(
                onClick = {
                    if (name.isNotBlank() && make.isNotBlank() && model.isNotBlank() && year.isNotBlank()) {
                        val vehicle = Vehicle(
                            id = vehicleId ?: UUID.randomUUID().toString(),
                            name = name,
                            make = make,
                            model = model,
                            year = year.toIntOrNull() ?: 2020,
                            vin = vin.ifBlank { null },
                            licensePlate = licensePlate.ifBlank { null },
                            odometerKm = odometerKm.toIntOrNull(),
                            createdAt = LocalDateTime.now(),
                            updatedAt = LocalDateTime.now()
                        )
                        viewModel.saveVehicle(vehicle)
                        onNavigateBack()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = name.isNotBlank() && make.isNotBlank() && model.isNotBlank() && year.isNotBlank()
            ) {
                Text(if (vehicleId == null) "Додати" else "Зберегти")
            }
        }
    }
}

