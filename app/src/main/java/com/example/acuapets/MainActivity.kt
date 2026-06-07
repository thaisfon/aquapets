package com.example.acuapets

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.acuapets.ui.screens.HomeScreen
import com.example.acuapets.ui.screens.registration.DecorationSelectionScreen
import com.example.acuapets.ui.screens.registration.GoalSelectionScreen
import com.example.acuapets.ui.screens.registration.InhabitantsSelectionScreen
import com.example.acuapets.ui.screens.registration.IncompleteAssistantScreen
import com.example.acuapets.ui.screens.registration.RegistrationStartScreen
import com.example.acuapets.ui.screens.registration.SizeRecommendationScreen
import com.example.acuapets.ui.screens.registration.StartFromScratchScreen
import com.example.acuapets.ui.screens.registration.TankDetailsScreen
import com.example.acuapets.ui.screens.registration.WaterTypeSelectionScreen
import com.example.acuapets.ui.theme.ACUAPETSTheme
import com.example.acuapets.ui.theme.DeepSeaBlue
import com.example.acuapets.ui.theme.PureWhite
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ACUAPETSTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                onNavigateToOption1 = { navController.navigate("registration_start") },
                onNavigateToOption2 = { navController.navigate("start_from_scratch") }
            )
        }
        composable("start_from_scratch") {
            StartFromScratchScreen(
                onLitersKnown = { liters -> 
                    navController.navigate("water_type_selection/true") // true = litros conocidos
                },
                onLitersUnknown = {
                    navController.navigate("water_type_selection/false") // false = litros desconocidos
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable("water_type_selection/{known}") { backStackEntry ->
            val known = backStackEntry.arguments?.getString("known") == "true"
            WaterTypeSelectionScreen(
                onTypeSelected = { isFresh ->
                    if (known) {
                        navController.navigate("inhabitants_selection")
                    } else {
                        navController.navigate("goal_selection/$isFresh")
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable("goal_selection/{isFresh}") { backStackEntry ->
            val isFresh = backStackEntry.arguments?.getString("isFresh") == "true"
            GoalSelectionScreen(
                isFreshWater = isFresh,
                onGoalSelected = { goal ->
                    navController.navigate("size_recommendation/$isFresh/$goal")
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable("size_recommendation/{isFresh}/{goal}") { backStackEntry ->
            val isFresh = backStackEntry.arguments?.getString("isFresh") == "true"
            val goal = backStackEntry.arguments?.getString("goal") ?: ""
            SizeRecommendationScreen(
                isFreshWater = isFresh,
                goal = goal,
                onAccept = { liters ->
                    navController.navigate("decoration_selection")
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable("decoration_selection") {
            DecorationSelectionScreen(
                onSelection = { isNatural ->
                    navController.navigate("inhabitants_selection")
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable("registration_start") {
            RegistrationStartScreen(
                onOptionEstablished = { navController.navigate("tank_details") },
                onOptionIncomplete = { navController.navigate("incomplete_assistant") },
                onBack = { navController.popBackStack() }
            )
        }
        composable("tank_details") {
            TankDetailsScreen(
                onNext = { name, capacity -> 
                    navController.navigate("inhabitants_selection") 
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable("incomplete_assistant") {
            IncompleteAssistantScreen(
                onFinish = { have, want ->
                    // Por ahora volvemos a home
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = true }
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable("inhabitants_selection") {
            InhabitantsSelectionScreen(
                onFinish = { speciesList ->
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = true }
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
