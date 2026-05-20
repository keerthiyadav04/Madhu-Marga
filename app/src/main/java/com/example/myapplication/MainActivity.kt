package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myapplication.ui.BeekeepingViewModel
import com.example.myapplication.ui.screens.*
import com.example.myapplication.ui.theme.MadhuMargaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MadhuMargaTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val viewModel: BeekeepingViewModel = viewModel()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Dashboard") },
                    label = { Text("Dashboard") },
                    selected = currentDestination?.route == "dashboard",
                    onClick = { navController.navigate("dashboard") }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = "Hives") },
                    label = { Text("Hives") },
                    selected = currentDestination?.route == "hives",
                    onClick = { navController.navigate("hives") }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.DateRange, contentDescription = "Flora") },
                    label = { Text("Flora") },
                    selected = currentDestination?.route == "flora",
                    onClick = { navController.navigate("flora") }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "dashboard",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("dashboard") { DashboardScreen(viewModel, navController) }
            composable("hives") { HiveListScreen(viewModel, navController) }
            composable("add_hive") { AddHiveScreen(viewModel, navController) }
            composable("flora") { FloraCalendarScreen() }
            
            composable(
                "inspection/{hiveId}",
                arguments = listOf(navArgument("hiveId") { type = NavType.IntType })
            ) { backStackEntry ->
                val hiveId = backStackEntry.arguments?.getInt("hiveId") ?: 0
                InspectionScreen(hiveId, viewModel, navController)
            }
            
            composable(
                "inspection_history/{hiveId}",
                arguments = listOf(navArgument("hiveId") { type = NavType.IntType })
            ) { backStackEntry ->
                val hiveId = backStackEntry.arguments?.getInt("hiveId") ?: 0
                InspectionHistoryScreen(hiveId, viewModel, navController)
            }

            composable(
                "harvest/{hiveId}",
                arguments = listOf(navArgument("hiveId") { type = NavType.IntType })
            ) { backStackEntry ->
                val hiveId = backStackEntry.arguments?.getInt("hiveId") ?: 0
                HarvestScreen(hiveId, viewModel, navController)
            }
        }
    }
}
