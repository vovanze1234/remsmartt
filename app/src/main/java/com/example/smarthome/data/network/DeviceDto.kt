package com.example.smarthome.data.network

data class DeviceDto(
    val id: String,
    val name: String,
    val type: String,
    val capabilities: List<Capability>?
)

data class Capability(
    val type: String,
    val state: State?
)

data class State(
    val instance: String,
    val value: Any
)
