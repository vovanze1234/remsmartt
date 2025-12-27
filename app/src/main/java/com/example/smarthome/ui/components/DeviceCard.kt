package com.example.smarthome.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.smarthome.R
import com.example.smarthome.ui.model.DeviceUiModel

@Composable
fun DeviceCard(
    device: DeviceUiModel,
    onToggle: (Boolean) -> Unit
) {
    val iconRes = DeviceIconMapper.getIcon(device.deviceType)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF2C2C2C)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            // 🔹 ИКОНКА
            if (iconRes != null) {
                Image(
                    painter = painterResource(id = iconRes),
                    contentDescription = null,
                    modifier = Modifier.size(48.dp),
                    contentScale = ContentScale.Fit
                )
            } else {
                Image(
                    painter = painterResource(id = R.drawable.ic_unknown),
                    contentDescription = null,
                    modifier = Modifier.size(48.dp),
                    contentScale = ContentScale.Fit
                )
            }

            // 🔹 ИМЯ УСТРОЙСТВА
            Text(
                text = device.name,
                style = MaterialTheme.typography.titleSmall,
                color = Color.White,
                maxLines = 2
            )

            // 🔹 ПЕРЕКЛЮЧАТЕЛЬ
            Switch(
                checked = device.isOn,
                onCheckedChange = onToggle
            )
        }
    }
}
