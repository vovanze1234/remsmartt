package com.example.smarthome.data.network

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST


data class UserInfoResponse(
    val devices: List<DeviceDto>
)

interface SmartHomeApi {
    @GET("v1.0/user/info")
    suspend fun getUserInfo(): UserInfoResponse

    @POST("v1.0/devices/actions")
    suspend fun sendDeviceAction(
        @Body request: DeviceActionRequest
    ): ApiResponse

}

