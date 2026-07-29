package com.example.connecttotheinternet

import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET

private const val BASE_URL = "https://fakestoreapi.com/"

interface ProductApiService {
    @GET("products")
    suspend fun getProducts(): List<Product>
}

object ProductApi {
    val retrofitService: ProductApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
            .create(ProductApiService::class.java)
    }
}