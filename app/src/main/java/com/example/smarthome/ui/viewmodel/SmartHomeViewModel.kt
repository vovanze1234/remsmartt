package com.example.smarthome.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smarthome.data.DeviceRepository
import com.example.smarthome.ui.model.DeviceUiModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SmartHomeViewModel(
    private val repository: DeviceRepository = DeviceRepository()
) : ViewModel() {

    private val _devices = MutableStateFlow<List<DeviceUiModel>>(emptyList())
    val devices: StateFlow<List<DeviceUiModel>> = _devices

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun loadDevices() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val result = repository.getAllDevices()

                _devices.value = result
                    .filterNot { dto ->
                        dto.name.contains("станция", ignoreCase = true)
                    }
                    .filterNot { dto ->
                        dto.name.contains("пульт", ignoreCase = true)
                    }
                    .map { dto ->
                        val onOffCapability =
                            dto.capabilities?.firstOrNull { it.type == "devices.capabilities.on_off" }

                        DeviceUiModel(
                            id = dto.id,
                            name = dto.name,
                            deviceType = dto.type,
                            isOn = (onOffCapability?.state?.value as? Boolean) ?: false
                        )
                    }

            } catch (e: Exception) {
                Log.e("API", "Ошибка загрузки", e)
                _error.value = e.message
            }

            _isLoading.value = false
        }
    }

    fun toggleDevice(deviceId: String, isOn: Boolean) {
        viewModelScope.launch {
            try {
                repository.setDevicePower(deviceId, isOn)
                loadDevices()
            } catch (e: Exception) {
                _error.value = "Ошибка управления устройством"
            }
        }
    }
}
