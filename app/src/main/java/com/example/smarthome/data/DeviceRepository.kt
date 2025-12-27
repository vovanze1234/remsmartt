package com.example.smarthome.data

import android.util.Log
import com.example.smarthome.data.network.*
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class DeviceRepository {

    private var api = ApiService.api

    suspend fun getAllDevices() = api.getUserInfo().devices


    suspend fun setDevicePower(deviceId: String, isOn: Boolean) {
        val request = DeviceActionRequest(
            devices = listOf(
                DeviceActionItem(
                    id = deviceId,
                    actions = listOf(
                        DeviceAction(
                            state = DeviceActionState(value = isOn)
                        )
                    )
                )
            )
        )
        api.sendDeviceAction(request)
    }
}
