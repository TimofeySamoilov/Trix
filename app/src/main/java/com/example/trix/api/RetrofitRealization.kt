package com.example.trix.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitRealization {

    private const val BASE_URL = "https://gnews.io/api/v4/"

    val api: TrixApi by lazy {

        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
            .create(TrixApi::class.java)
    }
}