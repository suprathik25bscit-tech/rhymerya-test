package com.rhymerya.heritage.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.FullscreenExit
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rhymerya.heritage.data.model.Rhyme
import com.rhymerya.heritage.data.repository.RhymeRepository
import com.rhymerya.heritage.ui.components.GradientBanner
import com.rhymerya.heritage.ui.components.RhymeryaCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RhymeDetailScreen(
    rhyme: Rhyme,
    isFavorite: Boolean,
    isPlaying: Boolean,
    audioProgress: Float,
    initialFontScale: Float = 1f,
    onBack: () -> Unit,
    onToggleFavorite: () -> Unit,
    onPlayPause: () -> Unit,
    onStopAudio: () -> Unit,
    onRelatedClick: (Rhyme) -> Unit
) {
    var fontScale by remember { mutableFloatStateOf(initialFontScale) }
    var isFullScreen by remember { mutableStateOf(false) }
    val relatedRhymes = remember(rhyme.id) {
        RhymeRepository.getByCategory(rhyme.category).filter { it.id != rhyme.id }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(rhyme.title, maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { isFullScreen = !isFullScreen }) {
                        Icon(
                            imageVector = if (isFullScreen) Icons.Default.FullscreenExit else Icons.Default.Fullscreen,
                            contentDescription = if (isFullScreen) "Exit full screen" else "Full screen reading"
                        )
                    }
                    IconButton(onClick = { fontScale = if (fontScale >= 1.4f) 1f else fontScale + 0.2f }) {
                        Icon(Icons.Default.FormatSize, contentDescription = "Adjust font size")
                    }
                    IconButton(onClick = onToggleFavorite) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Favorite",
                            tint = if (isFavorite) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                GradientBanner {
                    Column {
                        Text(
                            text = "${rhyme.language} • ${rhyme.category.displayName}",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = rhyme.title,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Audio Player Bar
            item {
                RhymeryaCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = onPlayPause) {
                                Icon(
                                    imageVector = if (isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                    contentDescription = if (isPlaying) "Pause" else "Play",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                            IconButton(onClick = onStopAudio) {
                                Icon(Icons.Default.Stop, contentDescription = "Stop")
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isPlaying) "Playing Rhyme Audio..." else "Listen to Rhyme",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                        LinearProgressIndicator(
                            progress = { audioProgress.coerceIn(0f, 1f) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            // Lyrics
            item {
                RhymeryaCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text("Lyrics", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = rhyme.lyrics,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontSize = (18f * fontScale).sp,
                                lineHeight = (28f * fontScale).sp
                            )
                        )
                        if (!rhyme.transliteration.isNullOrBlank()) {
                            Spacer(modifier = Modifier.height(14.dp))
                            Text("Transliteration", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = rhyme.transliteration,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontSize = (15f * fontScale).sp,
                                    lineHeight = (22f * fontScale).sp
                                )
                            )
                        }
                    }
                }
            }

            // Meaning, Origin & Cultural Importance
            item {
                RhymeryaCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Meaning", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(rhyme.meaning, style = MaterialTheme.typography.bodyMedium)

                        Text("Origin", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(rhyme.origin, style = MaterialTheme.typography.bodyMedium)

                        Text("Cultural Importance", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(rhyme.culturalImportance, style = MaterialTheme.typography.bodyMedium)

                        Text("Source Reference", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
                        Text(rhyme.sourceReference, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            if (relatedRhymes.isNotEmpty()) {
                item {
                    Text("Related Rhymes", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(8.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(relatedRhymes) { rel ->
                            RhymeryaCard(
                                modifier = Modifier.width(190.dp),
                                onClick = { onRelatedClick(rel) }
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(rel.title, style = MaterialTheme.typography.titleMedium, maxLines = 2)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(rel.language, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
