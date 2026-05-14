package com.devarakaadu.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.devarakaadu.ui.screens.*

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable("home") {
            HomeScreen(navController)
        }

        composable("grove_list") {
            GroveListScreen(navController)
        }

        composable("add_grove") {
            AddGroveScreen()
        }

        composable("myth") {

            val grove =
                navController.previousBackStackEntry
                    ?.savedStateHandle
                    ?.get<com.devarakaadu.model.Grove>("grove")

            grove?.let {

                MythScreen(
                    groveName = it.name,
                    myth = it.myth,
                    scientificFact = it.scientificFact,
                    rareSpecies = it.rareSpecies
                )
            }
        }

        composable("alert") {
            AlertScreen()
        }

        composable("map") {
            MapScreen()
        }

        composable("species_scan") {
            SpeciesScanScreen()
        }
    }
}