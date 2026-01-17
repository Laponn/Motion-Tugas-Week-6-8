package com.example.animeapp.data.repository

import com.example.animeapp.data.local.FavoriteAnimeDao
import com.example.animeapp.data.local.FavoriteAnimeEntity
import com.example.animeapp.data.remote.dto.AnimeDto
import com.example.animeapp.data.remote.retrofit.JikanApi
import com.example.animeapp.domain.model.Anime
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AnimeRepositoryImpl @Inject constructor(
    private val api: JikanApi,
    private val dao: FavoriteAnimeDao
) : AnimeRepository {

    override suspend fun getTopAnime(): List<Anime> =
        api.getTopAnime().data.map { it.toDomain() }

    override suspend fun searchAnime(q: String): List<Anime> =
        api.searchAnime(q).data.map { it.toDomain() }

    override fun getFavorites(): Flow<List<Anime>> =
        dao.getAllFavorites().map { list ->
            list.map { it.toDomain() }
        }

    override suspend fun toggleFavorite(anime: Anime) {
        if (dao.isFavorite(anime.id)) {
            dao.deleteById(anime.id)
        } else {
            dao.upsert(anime.toEntity())
        }
    }

    override suspend fun isFavorite(id: Int): Boolean = dao.isFavorite(id)
}

/** ✅ Mapper DTO -> Domain (sesuai DTO Gson snake_case) */
private fun AnimeDto.toDomain() = Anime(
    id = mal_id,
    title = title ?: "-",
    type = type ?: "-",
    episodes = episodes,
    score = score,
    rank = rank,
    imageUrl = images?.jpg?.image_url
)

/** ✅ Mapper Entity -> Domain */
private fun FavoriteAnimeEntity.toDomain() = Anime(
    id = id,
    title = title,
    type = type,
    episodes = episodes,
    score = score,
    rank = rank,
    imageUrl = imageUrl
)

/** ✅ Mapper Domain -> Entity */
private fun Anime.toEntity() = FavoriteAnimeEntity(
    id = id,
    title = title,
    type = type,
    episodes = episodes,
    score = score,
    rank = rank,
    imageUrl = imageUrl
)
