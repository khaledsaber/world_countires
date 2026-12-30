package com.example.nativeapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.nativeapp.ui.screens.countries.CountriesScreen
import com.example.nativeapp.ui.screens.detail.CountryDetailScreen
import com.example.nativeapp.ui.screens.splash.SplashScreen

object Routes { // we use object to make it a singleton
    const val SPLASH = "splash"
    const val COUNTRIES = "countries"
    const val COUNTRY_DETAIL = "country/{code}"

    fun countryDetail(code: String) = "country/$code"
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
            CountriesScreen(
                onCountryClick = { code ->
                    navController.navigate(Routes.countryDetail(code))
                }
            )
        }
        composable(
            route = Routes.COUNTRY_DETAIL,
            arguments = listOf(
                navArgument("code",) { type = NavType.StringType }
            )

        ) { backStackEntry ->
            CountryDetailScreen(
                code = backStackEntry.arguments?.getString("code").orEmpty(),
                onBack = { navController.popBackStack() }
            )
        }
    }
}
