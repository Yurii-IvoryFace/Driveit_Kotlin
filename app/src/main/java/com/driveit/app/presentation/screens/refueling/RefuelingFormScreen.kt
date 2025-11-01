package com.driveit.app.presentation.screens.refueling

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
import com.driveit.app.domain.entities.FuelType
import com.driveit.app.domain.entities.RefuelingEntry
import com.driveit.app.presentation.viewmodel.RefuelingViewModel
import com.driveit.app.presentation.viewmodel.VehicleViewModel
import java.time.LocalDateTime
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RefuelingFormScreen(
    refuelingId: String? = null,
    vehicleViewModel: VehicleViewModel = hiltViewModel(),
    refuelingViewModel: RefuelingViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val primaryVehicle by vehicleViewModel.primaryVehicle.collectAsState()
    
    var selectedFuelType by remember { mutableStateOf(FuelType.GASOLINE) }
    var volumeLiters by remember { mutableStateOf("") }
    var pricePerLiter by remember { mutableStateOf("") }
    var odometerKm by remember { mutableStateOf("") }
    var gasStation by remember { mutableStateOf("") }
    var isFullTank by remember { mutableStateOf(true) }
    var notes by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    
    // Calculate total
    val totalAmount = remember(volumeLiters, pricePerLiter) {
        val volume = volumeLiters.toDoubleOrNull() ?: 0.0
        val price = pricePerLiter.toDoubleOrNull() ?: 0.0
        volume * price
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (refuelingId == null) "Додати заправку" else "Редагувати заправку") },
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
        if (primaryVehicle == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                Text("Спочатку додайте автомобіль")
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Fuel type selector
                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = !expanded }
                ) {
                    OutlinedTextField(
                        value = "${selectedFuelType.icon} ${selectedFuelType.displayName}",
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Тип палива") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor()
                    )
                    
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        FuelType.values().forEach { type ->
                            DropdownMenuItem(
                                text = { Text("${type.icon} ${type.displayName}") },
                                onClick = {
                                    selectedFuelType = type
                                    expanded = false
                                }
                            )
                        }
                    }
                }
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = volumeLiters,
                        onValueChange = { if (it.isEmpty() || it.matches(Regex("^\\d*\\.?\\d*$"))) volumeLiters = it },
                        label = { Text("Об'єм (л) *") },
                        modifier = Modifier.weight(1f),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        placeholder = { Text("45.0") }
                    )
                    
                    OutlinedTextField(
                        value = pricePerLiter,
                        onValueChange = { if (it.isEmpty() || it.matches(Regex("^\\d*\\.?\\d*$"))) pricePerLiter = it },
                        label = { Text("Ціна/л (грн) *") },
                        modifier = Modifier.weight(1f),
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        placeholder = { Text("52.50") }
                    )
                }
                
                if (totalAmount > 0) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    ) {
                        Text(
                            text = "Загальна сума: ${String.format("%.2f", totalAmount)} грн",
                            modifier = Modifier.padding(16.dp),
                            style = MaterialTheme.typography.titleLarge
                        )
                    }
                }
                
                OutlinedTextField(
                    value = odometerKm,
                    onValueChange = { if (it.all { char -> char.isDigit() }) odometerKm = it },
                    label = { Text("Пробіг (км) *") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    placeholder = { Text("50000") }
                )
                
                OutlinedTextField(
                    value = gasStation,
                    onValueChange = { gasStation = it },
                    label = { Text("АЗС") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    placeholder = { Text("WOG, OKKO, Shell...") }
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
                ) {
                    Text("Повний бак")
                    Switch(
                        checked = isFullTank,
                        onCheckedChange = { isFullTank = it }
                    )
                }
                
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Нотатки") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 2,
                    maxLines = 4
                )
                
                Button(
                    onClick = {
                        if (volumeLiters.isNotBlank() && pricePerLiter.isNotBlank() && 
                            odometerKm.isNotBlank() && primaryVehicle != null) {
                            val refueling = RefuelingEntry(
                                id = refuelingId ?: UUID.randomUUID().toString(),
                                vehicleId = primaryVehicle!!.id,
                                date = LocalDateTime.now(),
                                volumeLiters = volumeLiters.toDouble(),
                                pricePerLiter = pricePerLiter.toDouble(),
                                totalAmount = totalAmount,
                                currency = "UAH",
                                odometerKm = odometerKm.toInt(),
                                fuelType = selectedFuelType,
                                isFullTank = isFullTank,
                                gasStation = gasStation.ifBlank { null },
                                notes = notes.ifBlank { null },
                                createdAt = LocalDateTime.now(),
                                updatedAt = LocalDateTime.now()
                            )
                            refuelingViewModel.addRefueling(refueling)
                            onNavigateBack()
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = volumeLiters.isNotBlank() && pricePerLiter.isNotBlank() && odometerKm.isNotBlank()
                ) {
                    Text(if (refuelingId == null) "Додати" else "Зберегти")
                }
            }
        }
    }
}

