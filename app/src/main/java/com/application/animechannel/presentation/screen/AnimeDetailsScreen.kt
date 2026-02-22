package com.application.animechannel.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Badge
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.application.animechannel.presentation.components.CastMonogramItem
import com.application.animechannel.presentation.components.FullScreenError
import com.application.animechannel.presentation.components.YoutubePlayer
import com.application.animechannel.presentation.viewModel.AnimeDetailsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnimeDetailsScreen(
    viewModel: AnimeDetailsViewModel = hiltViewModel(),
    animeId: Int,
    onClickBack: () -> Unit
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    // Trigger fetch on launch
    LaunchedEffect(animeId) {
        viewModel.loadAnimeDetails(animeId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(state.anime?.title ?: "Details") },
                navigationIcon = {
                    IconButton(onClick = onClickBack) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { padding ->
        if (state.isLoading) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else if (state.anime != null) {
            val anime = state.anime!!

            LazyColumn(modifier = Modifier.padding(padding).fillMaxSize()) {
                // 1. VIDEO PLAYER or IMAGE
                item {
                    val trailerId = state.anime?.trailer?.embedUrl
                    val posterUrl = state.anime?.images?.jpg?.largeImageUrl

                    if (!trailerId.isNullOrEmpty()) {
                        YoutubePlayer(
                            youtubeId = trailerId,
                            fallbackImageUrl = posterUrl // If YT fails, it shows this
                        )
                    } else {
                        // If no trailer ID exists at all, just show the image
                        AsyncImage(
                            model = posterUrl,
                            contentDescription = "Poster",
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16 / 9f)
                                .padding(horizontal = 16.dp)
                                .clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Crop
                        )
                    }
                }

                // 2. TITLE & STATS
                item {
                    Column(Modifier.padding(16.dp)) {
                        Text(anime.title ?: "", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Badge { Text("⭐ ${anime.score ?: "N/A"}") }
                            Spacer(Modifier.width(8.dp))
                            Text("${anime.episodes ?: 0} Episodes", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }

                // 3. GENRES
                item {
                    FlowRow(modifier = Modifier.padding(horizontal = 16.dp)) {
                        anime.genres?.forEach { genre ->
                            SuggestionChip(
                                onClick = {},
                                label = { Text(genre.name ?: "") },
                                modifier = Modifier.padding(end = 4.dp)
                            )
                        }
                    }
                }

                // 4. SYNOPSIS
                item {
                    Column(Modifier.padding(16.dp)) {
                        Text("Synopsis", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Text(anime.synopsis ?: "No synopsis available.", style = MaterialTheme.typography.bodyMedium)
                    }
                }

                // 5. MAIN CAST (Legal Constraint Handled here)
                item {
                    Text(
                        "Main Cast",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(16.dp)
                    )
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp), // Professional spacing
                        modifier = Modifier.padding(bottom = 16.dp)
                    ) {
                        items(state.characters) { characterData ->
                            // 1. Find the Japanese Voice Actor
                            val japaneseVoiceActor = characterData.voiceActors?.find {
                                it.language?.equals("Japanese", ignoreCase = true) == true
                            }?.person?.name

                            // 2. Format the names for the UI
                            val actorDisplay = formatAnimeName(japaneseVoiceActor)
                            val characterDisplay = formatAnimeName(characterData.character?.name)

                            CastMonogramItem(
                                characterName = characterDisplay,
                                actorName = actorDisplay
                            )
                        }
                    }
                }
            }
        }

        state.errorMessage?.let {
            if (state.characters.isEmpty() || state.anime == null) {
                FullScreenError(it) {
                    viewModel.retryFetchAnime(animeId)
                }
            }
        }
    }
}

fun formatAnimeName(name: String?): String {
    if (name == null) return "Unknown"
    return if (name.contains(",")) {
        val parts = name.split(",")
        "${parts[1].trim()} ${parts[0].trim()}"
    } else name
}