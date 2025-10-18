package com.example.practica1moviles22200234.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.practica1moviles22200234.ui.activity.PhysicalActivityScreen
import com.example.practica1moviles22200234.ui.car.CarCatalogScreen
import com.example.practica1moviles22200234.ui.menu.MenuScreen
import com.example.practica1moviles22200234.ui.water.WaterConsumptionScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = AppScreens.MenuScreen.route) {
        composable(AppScreens.MenuScreen.route) { MenuScreen(navController) }
        composable(AppScreens.WaterConsumptionScreen.route) { WaterConsumptionScreen(navController) }
        composable(AppScreens.PhysicalActivityScreen.route) { PhysicalActivityScreen(navController) }
        composable(AppScreens.CarCatalogScreen.route) { CarCatalogScreen(navController) }
    }
}
