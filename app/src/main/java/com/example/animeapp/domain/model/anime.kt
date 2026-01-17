package com.example.animeapp.domain.model

data class Anime(
    val id: Int,
    val title: String,
    val type: String,
    val episodes: Int?,
    val score: Double?,
    val rank: Int?,
    val imageUrl: String?
)
