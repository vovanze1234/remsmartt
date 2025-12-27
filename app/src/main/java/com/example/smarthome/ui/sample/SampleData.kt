package com.example.smarthome.ui.sample

data class RoomData(
    val name: String,
    val devices: Int
)

data class DeviceData(
    val name: String,
    val type: String,      // switch, temperature, camera
    val state: Any         // Boolean or Int
)

data class SceneData(
    val name: String
)

val sampleRooms = listOf(
    RoomData("Living room", 5),
    RoomData("Kitchen", 3),
    RoomData("Bedroom", 4),
    RoomData("Bathroom", 2)
)

val sampleDevices = listOf(
    DeviceData("Light", "switch", true),
    DeviceData("Thermostat", "temperature", 23),
    DeviceData("Camera", "camera", true),
    DeviceData("Socket", "switch", false)
)

val sampleScenes = listOf(
    SceneData("Away"),
    SceneData("Night"),
    SceneData("Cinema"),
    SceneData("Power off")
)
