package com.example.animeapp.mapper

import com.example.animeapp.data.remote.dto.AnimeDto
import com.example.animeapp.domain.model.Anime

fun AnimeDto.toDomain(): Anime {
    return Anime(
        id = mal_id,
        title = title ?: "-",
        type = type ?: "-",
        episodes = episodes,
        score = score,
        rank = rank,
        imageUrl = images?.jpg?.image_url
    )
}
