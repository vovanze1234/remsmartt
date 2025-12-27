package com.example.smarthome.data.network

data class DeviceActionRequest(
    val devices: List<DeviceActionItem>
)

data class DeviceActionItem(
    val id: String,
    val actions: List<DeviceAction>
)

data class DeviceAction(
    val type: String = "devices.capabilities.on_off",
    val state: DeviceActionState
)

data class DeviceActionState(
    val instance: String = "on",
    val value: Boolean
)
