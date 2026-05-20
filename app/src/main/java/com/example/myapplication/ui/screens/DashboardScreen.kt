package com.example.myapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.myapplication.ui.BeekeepingViewModel
import java.util.*

@Composable
fun DashboardScreen(viewModel: BeekeepingViewModel, navController: NavController) {
    val hives by viewModel.allHives.collectAsState()
    val allHarvests by viewModel.allHarvestLogs.collectAsState()
    val allInspections by viewModel.allInspectionLogs.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Madhu-Marga",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.ExtraBold
        )
        Text("AI-Guided Beekeeper Assistant", style = MaterialTheme.typography.bodyMedium)
        
        Spacer(modifier = Modifier.height(20.dp))

        // 1. Honey Flow Progress Bar
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Seasonal Honey Flow", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                LinearProgressIndicator(
                    progress = { 0.7f },
                    modifier = Modifier.fillMaxWidth().height(10.dp),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
                )
                Text("70% - Peak harvesting season approaching", style = MaterialTheme.typography.labelSmall)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // 2. AI GUIDED ADVICE (Decision Matrix)
        Text("AI Assistant Advice", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        val latestLog = allInspections.firstOrNull()
        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
        ) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Info, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = when {
                        latestLog == null -> "Register a hive and log an inspection to see colony health tips."
                        latestLog.activityLevel == "Low" -> "⚠️ Low Activity: Check for Varroa mites or ensure the colony has enough syrup."
                        latestLog.pestsSeen -> "⚠️ Pest Alert: Clean the bottom board and consider organic treatments."
                        !latestLog.queenSeen -> "🔍 Queen Check: Queen not seen. Monitor for 'Queen Cells' or reduced brood."
                        latestLog.activityLevel == "High" && latestLog.queenSeen -> "✨ Tip: Colony is thriving! Consider splitting the hive to prevent swarming."
                        else -> "✅ Healthy Hive: Continue regular monitoring and ensure water availability nearby."
                    },
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // 3. INTERVENTION ALERTS (Success Criteria)
        Text("Active Alerts", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        val lowActivityAlerts = allInspections.filter { it.activityLevel == "Low" }
        if (lowActivityAlerts.isEmpty()) {
            Text("No critical health issues detected.", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
        } else {
            lowActivityAlerts.take(2).forEach { alert ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFEBEE))
                ) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Warning, contentDescription = null, tint = Color.Red)
                        Spacer(modifier = Modifier.width(12.dp))
                        val hiveName = hives.find { it.id == alert.hiveId }?.tagId ?: "Hive #${alert.id}"
                        Text("Critical: Low Activity in $hiveName", color = Color.Red, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // 4. HARVEST COMPARISON (Success Criteria)
        Text("Harvest Tracker (Year-over-Year)", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        val thisYearQty = allHarvests.filter { isThisYear(it.date, currentYear) }.sumOf { it.quantity }
        val lastYearQty = allHarvests.filter { isThisYear(it.date, currentYear - 1) }.sumOf { it.quantity }

        Row(modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Column {
                Text("Year $currentYear", style = MaterialTheme.typography.labelSmall)
                Text("${thisYearQty} kg", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            }
            Column(horizontalAlignment = Alignment.End) {
                Text("Year ${currentYear - 1}", style = MaterialTheme.typography.labelSmall)
                Text("${lastYearQty} kg", style = MaterialTheme.typography.headlineMedium, color = Color.Gray, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(30.dp))
        Button(
            onClick = { navController.navigate("hives") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Manage Hive Register")
        }
        Spacer(modifier = Modifier.height(40.dp))
    }
}

private fun isThisYear(timestamp: Long, year: Int): Boolean {
    val cal = Calendar.getInstance().apply { timeInMillis = timestamp }
    return cal.get(Calendar.YEAR) == year
}
