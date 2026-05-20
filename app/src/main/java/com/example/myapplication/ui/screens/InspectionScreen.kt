package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.myapplication.ui.BeekeepingViewModel

@Composable
fun InspectionScreen(hiveId: Int, viewModel: BeekeepingViewModel, navController: NavController) {
    var queenSeen by remember { mutableStateOf(false) }
    var pestsSeen by remember { mutableStateOf(false) }
    var activityLevel by remember { mutableStateOf("Medium") }
    var notes by remember { mutableStateOf("") }
    
    var showInterventionDialog by remember { mutableStateOf(false) }
    var interventionMessage by remember { mutableStateOf("") }

    if (showInterventionDialog) {
        AlertDialog(
            onDismissRequest = { 
                showInterventionDialog = false
                navController.popBackStack()
            },
            title = { Text("AI Intervention Alert ⚠️") },
            text = { Text(interventionMessage) },
            confirmButton = {
                Button(onClick = { 
                    showInterventionDialog = false
                    navController.popBackStack()
                }) {
                    Text("Understood")
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Hive Inspection (Hive #$hiveId)",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = queenSeen, onCheckedChange = { queenSeen = it })
                    Text("Queen Seen?")
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = pestsSeen, onCheckedChange = { pestsSeen = it })
                    Text("Pests/Mites Seen?")
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text("Colony Activity Level", style = MaterialTheme.typography.titleMedium)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    listOf("Low", "Medium", "High").forEach { level ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            RadioButton(
                                selected = (activityLevel == level),
                                onClick = { activityLevel = level }
                            )
                            Text(level)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = notes,
            onValueChange = { notes = it },
            label = { Text("Observation Notes") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                viewModel.addInspection(hiveId, queenSeen, pestsSeen, activityLevel, notes)
                
                // Logic: Decision Matrix for Intervention Alert
                val advice = when {
                    activityLevel == "Low" -> "CRITICAL: Low activity detected. Check for starvation or disease immediately. Consider feeding sugar syrup."
                    pestsSeen -> "WARNING: Pests detected. Clean the bottom board and apply organic mite treatment if necessary."
                    !queenSeen -> "NOTICE: Queen not found. Monitor for emergency queen cells over the next 3 days."
                    else -> ""
                }

                if (advice.isNotEmpty()) {
                    interventionMessage = advice
                    showInterventionDialog = true
                } else {
                    navController.popBackStack()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Complete Inspection")
        }
    }
}
