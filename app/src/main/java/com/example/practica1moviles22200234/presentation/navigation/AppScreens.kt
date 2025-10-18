package com.example.practica1moviles22200234.presentation.navigation

sealed class AppScreens(val route: String) {
    object MenuScreen : AppScreens("menu_screen")
    object WaterConsumptionScreen : AppScreens("water_consumption_screen")
    object PhysicalActivityScreen : AppScreens("physical_activity_screen")
    object CarCatalogScreen : AppScreens("car_catalog_screen")
}
