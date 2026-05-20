package com.example.myapplication.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.myapplication.ui.BeekeepingViewModel

@Composable
fun HiveListScreen(viewModel: BeekeepingViewModel, navController: NavController) {
    val hives by viewModel.allHives.collectAsState(initial = emptyList())

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("add_hive") }) {
                Icon(Icons.Default.Add, contentDescription = "Add Hive")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            Text(
                text = "Your Hives",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(16.dp))

            if (hives.isEmpty()) {
                Text("No hives found. Tap + to add one.")
            } else {
                LazyColumn {
                    items(hives) { hive ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Column {
                                        Text(text = "Hive ID: ${hive.tagId}", fontWeight = FontWeight.Bold)
                                        Text(text = "Location: ${hive.location}")
                                    }
                                    IconButton(onClick = { navController.navigate("inspection_history/${hive.id}") }) {
                                        Icon(Icons.Default.Info, contentDescription = "History")
                                    }
                                }
                                
                                Spacer(modifier = Modifier.height(12.dp))
                                
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Button(
                                        onClick = { navController.navigate("inspection/${hive.id}") },
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text("Inspect")
                                    }
                                    OutlinedButton(
                                        onClick = { navController.navigate("harvest/${hive.id}") },
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Text("Harvest")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
