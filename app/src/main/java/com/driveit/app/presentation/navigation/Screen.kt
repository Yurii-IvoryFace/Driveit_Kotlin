package com.driveit.app.presentation.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Vehicles : Screen("vehicles")
    object VehicleDetail : Screen("vehicle/{vehicleId}") {
        fun createRoute(vehicleId: String) = "vehicle/$vehicleId"
    }
    object VehicleForm : Screen("vehicle/form?vehicleId={vehicleId}") {
        fun createRoute(vehicleId: String? = null) = 
            if (vehicleId != null) "vehicle/form?vehicleId=$vehicleId" 
            else "vehicle/form"
    }
    object Transactions : Screen("transactions")
    object TransactionForm : Screen("transaction/form?transactionId={transactionId}") {
        fun createRoute(transactionId: String? = null) = 
            if (transactionId != null) "transaction/form?transactionId=$transactionId" 
            else "transaction/form"
    }
    object Refueling : Screen("refueling")
    object RefuelingForm : Screen("refueling/form?refuelingId={refuelingId}") {
        fun createRoute(refuelingId: String? = null) = 
            if (refuelingId != null) "refueling/form?refuelingId=$refuelingId" 
            else "refueling/form"
    }
    object Reports : Screen("reports")
}

