package com.driveit.app.presentation.components.charts

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.patrykandpatrick.vico.compose.cartesian.CartesianChartHost
import com.patrykandpatrick.vico.compose.cartesian.axis.rememberBottomAxis
import com.patrykandpatrick.vico.compose.cartesian.axis.rememberStartAxis
import com.patrykandpatrick.vico.compose.cartesian.layer.rememberLineCartesianLayer
import com.patrykandpatrick.vico.compose.cartesian.rememberCartesianChart
import com.patrykandpatrick.vico.core.cartesian.data.CartesianChartModelProducer
import com.patrykandpatrick.vico.core.cartesian.data.lineSeries

/**
 * Компонент для відображення графіка витрати палива (л/100км)
 */
@Composable
fun FuelEfficiencyChart(
    data: List<Pair<Float, Float>>, // (x - date index, y - efficiency in L/100km)
    modifier: Modifier = Modifier,
    title: String = "Витрата палива (л/100км)"
) {
    Card(
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge
            )
            Spacer(modifier = Modifier.height(16.dp))
            
            if (data.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentAlignment = androidx.compose.ui.Alignment.Center
                ) {
                    Text("Недостатньо даних для розрахунку")
                }
            } else {
                val modelProducer = CartesianChartModelProducer.build()
                
                androidx.compose.runtime.LaunchedEffect(data) {
                    modelProducer.tryRunTransaction {
                        lineSeries { series(data.map { it.first }, data.map { it.second }) }
                    }
                }
                
                CartesianChartHost(
                    chart = rememberCartesianChart(
                        rememberLineCartesianLayer(),
                        startAxis = rememberStartAxis(),
                        bottomAxis = rememberBottomAxis()
                    ),
                    modelProducer = modelProducer,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                if (data.isNotEmpty()) {
                    val avgEfficiency = data.map { it.second }.average()
                    Text(
                        text = "Середня: ${String.format("%.2f", avgEfficiency)} л/100км",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

/**
 * Компонент для відображення порівняння цін на паливо
 */
@Composable
fun FuelPriceComparisonCard(
    averagePrice: Double,
    minPrice: Double,
    maxPrice: Double,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Ціни на паливо",
                style = MaterialTheme.typography.titleLarge
            )
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                PriceColumn("Середня", averagePrice)
                PriceColumn("Мінімальна", minPrice)
                PriceColumn("Максимальна", maxPrice)
            }
        }
    }
}

@Composable
private fun PriceColumn(label: String, price: Double) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )
        Text(
            text = String.format("%.2f грн/л", price),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary
        )
    }
}

