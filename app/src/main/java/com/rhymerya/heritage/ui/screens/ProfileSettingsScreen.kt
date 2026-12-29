package com.rhymerya.heritage.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.rhymerya.heritage.data.local.entity.UserSettingsEntity
import com.rhymerya.heritage.ui.components.RhymeryaCard

@Composable
fun ProfileSettingsScreen(
    userName: String,
    userEmail: String,
    favoritesCount: Int,
    historyCount: Int,
    achievementsCount: Int,
    settings: UserSettingsEntity,
    onUpdateSettings: (UserSettingsEntity) -> Unit,
    onOpenFavorites: () -> Unit,
    onSignOut: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            RhymeryaCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = userName.take(1).uppercase(),
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column {
                        Text(userName, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(userEmail, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                RhymeryaCard(modifier = Modifier.weight(1f), onClick = onOpenFavorites) {
                    Column(modifier = Modifier.padding(14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("$favoritesCount", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("Favorites", style = MaterialTheme.typography.labelSmall)
                    }
                }
                RhymeryaCard(modifier = Modifier.weight(1f)) {
                    Column(modifier = Modifier.padding(14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("$historyCount", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("History", style = MaterialTheme.typography.labelSmall)
                    }
                }
                RhymeryaCard(modifier = Modifier.weight(1f)) {
                    Column(modifier = Modifier.padding(14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("$achievementsCount", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("Badges", style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }

        item {
            RhymeryaCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Preferences", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)

                    Text("Language", style = MaterialTheme.typography.titleMedium)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = settings.languageCode == "en",
                            onClick = { onUpdateSettings(settings.copy(languageCode = "en")) },
                            label = { Text("English") }
                        )
                        FilterChip(
                            selected = settings.languageCode == "ta",
                            onClick = { onUpdateSettings(settings.copy(languageCode = "ta")) },
                            label = { Text("தமிழ் (Tamil)") }
                        )
                    }

                    Text("Theme", style = MaterialTheme.typography.titleMedium)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("system" to "System", "light" to "Light", "dark" to "Dark").forEach { (mode, label) ->
                            FilterChip(
                                selected = settings.themeMode == mode,
                                onClick = { onUpdateSettings(settings.copy(themeMode = mode)) },
                                label = { Text(label) }
                            )
                        }
                    }

                    Text("Reading Font Scale: ${String.format("%.1fx", settings.fontScale)}", style = MaterialTheme.typography.titleMedium)
                    Slider(
                        value = settings.fontScale,
                        onValueChange = { onUpdateSettings(settings.copy(fontScale = it)) },
                        valueRange = 0.8f..1.4f
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Offline Audio", style = MaterialTheme.typography.bodyLarge)
                        Switch(
                            checked = settings.audioEnabled,
                            onCheckedChange = { onUpdateSettings(settings.copy(audioEnabled = it)) }
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Daily Rhyme Reminders", style = MaterialTheme.typography.bodyLarge)
                        Switch(
                            checked = settings.notificationsEnabled,
                            onCheckedChange = { onUpdateSettings(settings.copy(notificationsEnabled = it)) }
                        )
                    }

                    Text(
                        text = "Privacy: All accounts, favorites, history, and quiz progress are stored 100% locally on your device.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        item {
            Button(
                onClick = onSignOut,
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Sign Out")
            }
        }
    }
}
