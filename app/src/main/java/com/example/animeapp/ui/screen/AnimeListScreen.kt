package com.example.animeapp.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.animeapp.ui.component.AnimeCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnimeListScreen(
    onOpenFavorites: () -> Unit,
    vm: AnimeViewModel = hiltViewModel()
) {
    val state by vm.state.collectAsState()
    var showSearch by remember { mutableStateOf(false) }
    var keyword by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("MotionAnimeList") },
                actions = {
                    IconButton(onClick = { showSearch = true }) {
                        Icon(Icons.Filled.Search, contentDescription = "Search")
                    }
                    IconButton(onClick = onOpenFavorites) {
                        Icon(Icons.Filled.Favorite, contentDescription = "Favorites")
                    }
                }
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {

            when {
                state.loading -> {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        repeat(6) {
                            Card(
                                modifier = Modifier.fillMaxWidth().height(88.dp),
                                shape = MaterialTheme.shapes.extraLarge
                            ) {}
                        }
                    }
                }

                state.error != null -> {
                    Column(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Gagal ambil data 😭")
                        Spacer(Modifier.height(8.dp))
                        Text(
                            state.error ?: "Error",
                            style = MaterialTheme.typography.bodySmall
                        )
                        Spacer(Modifier.height(14.dp))
                        Button(onClick = { vm.loadTop() }) {
                            Text("Coba lagi")
                        }
                    }
                }

                else -> {
                    Column(Modifier.fillMaxSize()) {
                        Text(
                            text = "🔥 Top Anime",
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                        )

                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(12.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(state.items, key = { it.id }) { anime ->
                                val isFav = state.favoritesIds.contains(anime.id)

                                AnimeCard(
                                    anime = anime,
                                    isFavorite = isFav,
                                    onToggleFavorite = { vm.toggleFavorite(anime) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    // Search Dialog
    if (showSearch) {
        AlertDialog(
            onDismissRequest = { showSearch = false },
            title = { Text("Search Anime") },
            text = {
                OutlinedTextField(
                    value = keyword,
                    onValueChange = { keyword = it },
                    singleLine = true,
                    label = { Text("Keyword") }
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    showSearch = false
                    vm.search(keyword)
                }) { Text("Search") }
            },
            dismissButton = {
                TextButton(onClick = {
                    keyword = ""
                    showSearch = false
                    vm.loadTop()
                }) { Text("Clear") }
            }
        )
    }
}
