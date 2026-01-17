package com.example.animeapp.data.repository

import com.example.animeapp.domain.model.Anime
import kotlinx.coroutines.flow.Flow

interface AnimeRepository {
    suspend fun getTopAnime(): List<Anime>
    suspend fun searchAnime(q: String): List<Anime>

    fun getFavorites(): Flow<List<Anime>>
    suspend fun toggleFavorite(anime: Anime)
    suspend fun isFavorite(id: Int): Boolean
}
