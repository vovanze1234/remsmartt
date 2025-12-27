package com.example.smarthome.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.smarthome.ui.sample.SceneData

@Composable
fun ScenarioChip(scene: SceneData) {
    Box(
        modifier = Modifier
            .padding(end = 12.dp)
            .background(
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                shape = MaterialTheme.shapes.small
            )
            .clickable { /* Execute scene */ }
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        Text(text = scene.name)
    }
}
