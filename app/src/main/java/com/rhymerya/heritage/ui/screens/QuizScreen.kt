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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.rhymerya.heritage.ui.components.RhymeryaCard

data class QuizQuestion(
    val category: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int
)

@Composable
fun QuizScreen(
    onQuizCompleted: (category: String, score: Int, total: Int) -> Unit
) {
    val categories = listOf("Tamil", "English", "Indian Heritage", "Nature")
    var selectedCategory by remember { mutableStateOf(categories.first()) }
    var currentIdx by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<Int?>(null) }
    var finished by remember { mutableStateOf(false) }

    val allQuestions = remember {
        listOf(
            QuizQuestion("Tamil", "What does 'நிலா' (Nila) mean?", listOf("Moon", "Sun", "River", "Tree"), 0),
            QuizQuestion("Tamil", "Who composed Aathichoodi?", listOf("Avvaiyar", "Bharathiyar", "Kamban", "Thiruvalluvar"), 0),
            QuizQuestion("English", "Who wrote 'The Star' (Twinkle, Twinkle)?", listOf("Jane Taylor", "Mother Goose", "Robert Louis Stevenson", "Edward Lear"), 0),
            QuizQuestion("English", "In 'Hickory Dickory Dock', what ran up the clock?", listOf("Mouse", "Cat", "Bird", "Fox"), 0),
            QuizQuestion("Indian Heritage", "In 'Machli Jal Ki Rani Hai', what is life for the fish?", listOf("Water", "Sky", "Forest", "Sand"), 0),
            QuizQuestion("Indian Heritage", "Who is affectionately called 'Chanda Mama'?", listOf("The Moon", "The Sun", "A Star", "A Cloud"), 0),
            QuizQuestion("Nature", "In 'Kakkai Kuruvi', which birds are called our kin?", listOf("Crow & Sparrow", "Eagle & Owl", "Swan & Duck", "Peacock & Dove"), 0),
            QuizQuestion("Nature", "In 'Row, Row, Row Your Boat', where do you row?", listOf("Down the stream", "Up the hill", "Across the desert", "In the sky"), 0)
        )
    }

    val questions = remember(selectedCategory) { allQuestions.filter { it.category == selectedCategory } }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = "Heritage Quiz",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(categories) { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = {
                            selectedCategory = cat
                            currentIdx = 0
                            score = 0
                            selectedOption = null
                            finished = false
                        },
                        label = { Text(cat) }
                    )
                }
            }
        }

        if (finished) {
            item {
                val badge = when {
                    score == questions.size -> "Gold Heritage Scholar"
                    score >= 1 -> "Silver Rhyme Explorer"
                    else -> "Bronze Learner"
                }
                RhymeryaCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text("Quiz Complete!", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                        Text("Score: $score / ${questions.size}", style = MaterialTheme.typography.titleLarge)
                        Text("Badge Earned: $badge", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.secondary)
                        Button(onClick = {
                            currentIdx = 0
                            score = 0
                            selectedOption = null
                            finished = false
                        }) {
                            Text("Retry Quiz")
                        }
                    }
                }
            }
        } else if (questions.isNotEmpty()) {
            val q = questions[currentIdx]
            item {
                LinearProgressIndicator(
                    progress = { (currentIdx + 1).toFloat() / questions.size },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(10.dp))
                RhymeryaCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Question ${currentIdx + 1} of ${questions.size}", style = MaterialTheme.typography.labelLarge)
                        Text(q.question, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)

                        q.options.forEachIndexed { idx, opt ->
                            OutlinedButton(
                                onClick = {
                                    if (selectedOption == null) {
                                        selectedOption = idx
                                        if (idx == q.correctIndex) score++
                                    }
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(opt)
                            }
                        }

                        if (selectedOption != null) {
                            val isCorrect = selectedOption == q.correctIndex
                            Text(
                                text = if (isCorrect) "Correct!" else "Incorrect. Answer: ${q.options[q.correctIndex]}",
                                color = if (isCorrect) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodyLarge
                            )
                            Button(onClick = {
                                if (currentIdx + 1 < questions.size) {
                                    currentIdx++
                                    selectedOption = null
                                } else {
                                    finished = true
                                    onQuizCompleted(selectedCategory, score, questions.size)
                                }
                            }) {
                                Text(if (currentIdx + 1 < questions.size) "Next" else "See Results")
                            }
                        }
                    }
                }
            }
        }
    }
}
