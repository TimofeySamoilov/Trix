package com.example.trix.api

import com.example.trix.models.Articles
import retrofit2.http.GET
import retrofit2.http.Query

interface TrixApi {

    @GET("top-headlines")
    suspend fun getNews(

        @Query("country")
        country: String = "us",

        @Query("apikey")
        apiKey: String

    ): Articles
}