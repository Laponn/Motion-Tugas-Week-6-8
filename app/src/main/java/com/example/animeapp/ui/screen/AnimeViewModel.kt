package com.example.animeapp.ui.screen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.animeapp.data.repository.AnimeRepository
import com.example.animeapp.domain.model.Anime
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AnimeUiState(
    val loading: Boolean = false,
    val error: String? = null,
    val items: List<Anime> = emptyList(),
    val favoritesIds: Set<Int> = emptySet()
)

@HiltViewModel
class AnimeViewModel @Inject constructor(
    private val repo: AnimeRepository
) : ViewModel() {

    private val _state = MutableStateFlow(AnimeUiState())
    val state: StateFlow<AnimeUiState> = _state.asStateFlow()

    init {
        loadTop()
        observeFavoritesIds()
    }

    private fun observeFavoritesIds() {
        viewModelScope.launch {
            repo.getFavorites().collect { favs ->
                _state.update {
                    it.copy(
                        favoritesIds = favs.map { a -> a.id }.toSet()
                    )
                }
            }
        }
    }

    fun loadTop() = viewModelScope.launch {
        _state.update { it.copy(loading = true, error = null) }

        runCatching { repo.getTopAnime() }
            .onSuccess { list ->
                _state.update { it.copy(loading = false, items = list) }
            }
            .onFailure { e ->
                _state.update { it.copy(loading = false, error = e.message ?: "Error") }
            }
    }

    fun search(q: String) = viewModelScope.launch {
        if (q.isBlank()) return@launch

        _state.update { it.copy(loading = true, error = null) }

        runCatching { repo.searchAnime(q) }
            .onSuccess { list ->
                _state.update { it.copy(loading = false, items = list) }
            }
            .onFailure { e ->
                _state.update { it.copy(loading = false, error = e.message ?: "Error") }
            }
    }

    fun toggleFavorite(anime: Anime) = viewModelScope.launch {
        repo.toggleFavorite(anime)
        // tidak perlu update manual, karena observeFavoritesIds() auto refresh
    }
}
