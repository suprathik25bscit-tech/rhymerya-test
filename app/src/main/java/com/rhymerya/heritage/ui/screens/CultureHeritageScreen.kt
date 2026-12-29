package com.rhymerya.heritage.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AssistChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.rhymerya.heritage.data.model.IllustrationTheme
import com.rhymerya.heritage.data.model.Rhyme
import com.rhymerya.heritage.data.repository.RhymeRepository
import com.rhymerya.heritage.ui.components.RhymeIllustration
import com.rhymerya.heritage.ui.components.RhymeryaCard

private data class HeritageArticle(
    val title: String,
    val subtitle: String,
    val body: String,
    val source: String,
    val theme: IllustrationTheme,
    val relatedRhymeId: String
)

@Composable
fun CultureHeritageScreen(
    onRhymeClick: (Rhyme) -> Unit
) {
    val articles = remember {
        listOf(
            HeritageArticle(
                title = "Tamil Oral Lullabies (Thaalattu)",
                subtitle = "Centuries of gentle rhythm and poetic imagery",
                body = "In Tamil households, lullabies like 'Nila Nila Odi Vaa' connect children with nature—the moon, jasmine flowers, and hills—while nurturing early language rhythm.",
                source = "Tamil Folk Literature Archive",
                theme = IllustrationTheme.MOON,
                relatedRhymeId = "ta_nila_nila"
            ),
            HeritageArticle(
                title = "Pongal & Harvest Folk Traditions",
                subtitle = "Gratitude to sun, earth, and farmers",
                body = "During Thai Pongal, families gather to boil fresh rice and chant 'Pongalo Pongal', celebrating abundance, community, and ecological harmony.",
                source = "South Indian Cultural Heritage",
                theme = IllustrationTheme.FESTIVAL,
                relatedRhymeId = "ta_pongal_folk"
            ),
            HeritageArticle(
                title = "Indian Folk Music & Story Rhymes",
                subtitle = "Playful verses across regions",
                body = "Classic Indian rhymes such as 'Chanda Mama Door Ke' and 'Machli Jal Ki Rani Hai' blend affection, family warmth, and empathy for living creatures.",
                source = "Indian Children's Oral Tradition",
                theme = IllustrationTheme.FAMILY,
                relatedRhymeId = "in_chanda_mama"
            ),
            HeritageArticle(
                title = "Origins of English Nursery Rhymes",
                subtitle = "From 18th-century chapbooks to modern classrooms",
                body = "Many English nursery rhymes began as oral chants and moral poems in 18th-century England, including Jane Taylor's 'The Star' (1806).",
                source = "Oxford Dictionary of Nursery Rhymes",
                theme = IllustrationTheme.STARS,
                relatedRhymeId = "en_twinkle"
            )
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Culture & Heritage",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Stories behind the rhymes we sing",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        items(articles) { article ->
            RhymeryaCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    RhymeIllustration(
                        theme = article.theme,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(article.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text(article.subtitle, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(article.body, style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Source: ${article.source}", style = MaterialTheme.typography.labelSmall)
                    val related = RhymeRepository.getById(article.relatedRhymeId)
                    if (related != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        AssistChip(
                            onClick = { onRhymeClick(related) },
                            label = { Text("Read: ${related.title}") }
                        )
                    }
                }
            }
        }
    }
}
