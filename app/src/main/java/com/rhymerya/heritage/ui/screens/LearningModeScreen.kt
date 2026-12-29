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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.rhymerya.heritage.ui.components.RhymeryaCard

private data class VocabItem(val word: String, val transliteration: String, val meaning: String, val origin: String)
private data class BlankQuestion(val prompt: String, val options: List<String>, val answer: String)

@Composable
fun LearningModeScreen(
    onOpenQuiz: () -> Unit
) {
    var mode by remember { mutableIntStateOf(0) } // 0 = Vocab, 1 = Rhyming, 2 = Fill in the blanks
    var blankIdx by remember { mutableIntStateOf(0) }
    var blankFeedback by remember { mutableStateOf<String?>(null) }
    var score by remember { mutableIntStateOf(0) }

    val vocabList = remember {
        listOf(
            VocabItem("நிலா", "Nila", "Moon", "Tamil"),
            VocabItem("அறம்", "Aram", "Righteousness / Virtue", "Tamil (Aathichoodi)"),
            VocabItem("மல்லிகை", "Malligai", "Jasmine flower", "Tamil"),
            VocabItem("பொங்கல்", "Pongal", "Harvest festival / Overflowing", "Tamil"),
            VocabItem("Twinkle", "Twinkle", "Shine with a flickering light", "English")
        )
    }

    val blankQuestions = remember {
        listOf(
            BlankQuestion("Twinkle, twinkle, little ____", listOf("star", "moon", "cloud"), "star"),
            BlankQuestion("நிலா நிலா ____ வா", listOf("ஓடி", "பாடி", "ஆடி"), "ஓடி"),
            BlankQuestion("Baa, baa, ____ sheep", listOf("black", "white", "blue"), "black"),
            BlankQuestion("மலை மீது ____ வா", listOf("ஏறி", "இறங்கி", "நின்று"), "ஏறி")
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = "Learning Mode",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Vocabulary", "Rhyming", "Fill Blanks").forEachIndexed { i, label ->
                    FilterChip(
                        selected = mode == i,
                        onClick = { mode = i },
                        label = { Text(label) }
                    )
                }
            }
        }

        when (mode) {
            0 -> items(vocabList) { item ->
                RhymeryaCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("${item.word} (${item.transliteration})", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Meaning: ${item.meaning}", style = MaterialTheme.typography.bodyMedium)
                        Text("Origin: ${item.origin}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                    }
                }
            }
            1 -> item {
                val pairs = listOf("Star ↔ Are", "High ↔ Sky", "Wall ↔ Fall", "வா ↔ வா", "வீசு ↔ வீசு")
                RhymeryaCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Rhyming Word Pairs", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        pairs.forEach { pair ->
                            Text("• $pair", style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
            }
            2 -> item {
                val q = blankQuestions[blankIdx % blankQuestions.size]
                RhymeryaCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Score: $score", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                        Text(q.prompt, style = MaterialTheme.typography.titleLarge)
                        q.options.forEach { opt ->
                            OutlinedButton(
                                onClick = {
                                    if (opt == q.answer) {
                                        score++
                                        blankFeedback = "Correct! '$opt' completes the line."
                                    } else {
                                        blankFeedback = "Try again! Hint: ${q.answer}"
                                    }
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(opt)
                            }
                        }
                        if (blankFeedback != null) {
                            Text(blankFeedback!!, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.secondary)
                            Button(onClick = {
                                blankIdx++
                                blankFeedback = null
                            }) {
                                Text("Next Question")
                            }
                        }
                    }
                }
            }
        }

        item {
            Button(onClick = onOpenQuiz, modifier = Modifier.fillMaxWidth()) {
                Text("Take Heritage Quiz")
            }
        }
    }
}
