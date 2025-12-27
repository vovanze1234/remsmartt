package com.example.smarthome.ui.components

import androidx.annotation.DrawableRes
import com.example.smarthome.R

object DeviceIconMapper {

    @DrawableRes
    fun getIcon(type: String): Int? {
        return when (type) {
            "devices.types.light.ceiling" -> R.drawable.lamp
            "devices.types.socket" -> R.drawable.lamp
            "devices.types.light" -> R.drawable.lamp
            "devices.types.light.strip" -> R.drawable.lamp
            "devices.types.vacuum_cleaner" -> R.drawable.vacumemachine
            "devices.types.humidifier" -> R.drawable.difi
            "devices.types.sensor.climate" -> R.drawable.temperature
            "devices.types.cooking.kettle" -> R.drawable.teapote
            "devices.types.thermostat.ac" -> R.drawable.conditionary

            else -> null
        }
    }
}
