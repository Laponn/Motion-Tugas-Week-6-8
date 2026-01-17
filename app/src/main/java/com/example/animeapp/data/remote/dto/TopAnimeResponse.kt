package com.example.animeapp.data.remote.dto

data class TopAnimeResponse(
    val data: List<AnimeDto>
)

data class AnimeDto(
    val mal_id: Int,
    val title: String?,
    val type: String?,
    val episodes: Int?,
    val score: Double?,
    val rank: Int?,
    val images: ImagesDto?
)

data class ImagesDto(
    val jpg: JpgDto?
)

data class JpgDto(
    val image_url: String?
)
