package com.example.smarthome.data.network

object ApiService {
    private val retrofit = RetrofitClient.getClient()
    val api: SmartHomeApi = retrofit.create(SmartHomeApi::class.java)
}
