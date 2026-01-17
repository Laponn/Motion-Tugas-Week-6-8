package com.example.animeapp.data.remote.retrofit

import com.example.animeapp.data.remote.dto.TopAnimeResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface JikanApi {
    @GET("v4/top/anime")
    suspend fun getTopAnime(): TopAnimeResponse

    @GET("v4/anime")
    suspend fun searchAnime(@Query("q") q: String): TopAnimeResponse
}

