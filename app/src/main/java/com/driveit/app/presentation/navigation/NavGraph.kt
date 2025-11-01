package com.driveit.app.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.driveit.app.presentation.screens.home.HomeScreen
import com.driveit.app.presentation.screens.vehicles.VehiclesScreen
import com.driveit.app.presentation.screens.transactions.TransactionsScreen
import com.driveit.app.presentation.screens.refueling.RefuelingScreen
import com.driveit.app.presentation.screens.reports.ReportsScreen

@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: String = Screen.Home.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToVehicles = { navController.navigate(Screen.Vehicles.route) },
                onNavigateToTransactions = { navController.navigate(Screen.Transactions.route) },
                onNavigateToRefueling = { navController.navigate(Screen.Refueling.route) }
            )
        }
        
        composable(Screen.Vehicles.route) {
            VehiclesScreen(
                onNavigateBack = { navController.popBackStack() },
                onVehicleClick = { vehicleId ->
                    navController.navigate(Screen.VehicleDetail.createRoute(vehicleId))
                },
                onAddVehicle = {
                    navController.navigate(Screen.VehicleForm.createRoute())
                }
            )
        }
        
        composable(Screen.Transactions.route) {
            TransactionsScreen(
                onNavigateBack = { navController.popBackStack() },
                onAddTransaction = {
                    navController.navigate(Screen.TransactionForm.createRoute())
                }
            )
        }
        
        composable(Screen.Refueling.route) {
            RefuelingScreen(
                onNavigateBack = { navController.popBackStack() },
                onAddRefueling = {
                    navController.navigate(Screen.RefuelingForm.createRoute())
                }
            )
        }
        
        composable(Screen.Reports.route) {
            ReportsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}

