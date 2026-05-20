package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class FloraItem(val month: String, val flowers: String, val status: String)

@Composable
fun FloraCalendarScreen() {
    val calendar = listOf(
        FloraItem("January", "Mustard, Eucalyptus", "High Flow"),
        FloraItem("March", "Lychee, Citrus", "Peak Flow"),
        FloraItem("June", "Sunflower, Neem", "Maintenance"),
        FloraItem("September", "Multiflora, Ber", "Moderate Flow"),
        FloraItem("November", "Rapeseed", "High Flow")
    )

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(
            text = "Flora Calendar",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
        Text("Guide for local bee forage", style = MaterialTheme.typography.bodyMedium)
        
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(calendar) { item ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (item.status == "Peak Flow") MaterialTheme.colorScheme.primaryContainer 
                                         else MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(item.month, fontWeight = FontWeight.Bold)
                            Text(item.flowers, style = MaterialTheme.typography.bodySmall)
                        }
                        Text(item.status, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
    }
}
