package com.example.smarthome.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RoomCard(
    name: String,        // <-- имя комнаты
    devices: Int         // <-- количество устройств
) {
    Card(
        modifier = Modifier
            .padding(8.dp)
            .width(140.dp)
            .height(100.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = name, color = MaterialTheme.colorScheme.onSurface)
            Text(text = "$devices devices", color = MaterialTheme.colorScheme.onSurface)
        }
    }
}
