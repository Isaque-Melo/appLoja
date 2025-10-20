package com.example.apploja.network

import com.example.apploja.data.Dados
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import  retrofit2.Response

interface ApiService {
    // A URL final será: http://10.0.2.2:3000/ + api/dados
    @GET("api/dados")
    suspend fun getDados(): Response<Dados>
}

object RetrofitClient {
    private const val BASE_URL = "http://10.0.2.2:3000/"

    val instance: ApiService by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        retrofit.create(ApiService::class.java)
    }
}
