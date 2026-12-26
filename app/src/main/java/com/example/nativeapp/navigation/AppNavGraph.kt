package com.example.nativeapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.nativeapp.ui.screens.countries.CountriesScreen
import com.example.nativeapp.ui.screens.splash.SplashScreen

object Routes { // we use object to make it a singleton
    const val SPLASH = "splash"
    const val COUNTRIES = "countries"
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(
                onNavigateToCountries = {
                     navController.navigate(Routes.COUNTRIES) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                     }
                }
            )
        }
        composable(Routes.COUNTRIES) {
            CountriesScreen()
        }
    }
}
