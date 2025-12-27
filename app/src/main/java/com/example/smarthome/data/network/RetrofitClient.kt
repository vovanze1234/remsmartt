package com.example.smarthome.data.network

import android.util.Log
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private const val BASE_URL = "https://api.iot.yandex.net/"
    private const val TOKEN = "y0__xD0trClARjNoDwgkvOmzxUwp9_35wfcHvH-7QCFlvb3Blhx5p59mlu33Q"

    private fun authInterceptor() = Interceptor { chain ->
        Log.d("API", "loadAllDevices запущен2")
                val request = chain.request().newBuilder()
            .addHeader("Authorization", "Bearer $TOKEN")
            .addHeader("Content-Type", "application/json")
            .build()


        Log.d("API", "Отправка запроса на ${request.url} с заголовками: ${request.headers}")
        val response = chain.proceed(request)
        Log.d("API", "Код ответа: ${response.code}")
        response
    }


    fun getClient(): Retrofit {
        val logging = HttpLoggingInterceptor { message -> Log.d("API", message) }
        logging.level = HttpLoggingInterceptor.Level.BODY

        val client = OkHttpClient.Builder()
            .addInterceptor(authInterceptor())
            .addInterceptor(logging)
            .build()

        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}
