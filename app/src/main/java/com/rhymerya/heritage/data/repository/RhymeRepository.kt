package com.rhymerya.heritage.data.repository

import com.rhymerya.heritage.data.model.Rhyme
import com.rhymerya.heritage.data.model.RhymeCategory

object RhymeRepository {
    val allRhymes: List<Rhyme> by lazy {
        EnglishRhymesData.rhymes + TamilIndianRhymesData.rhymes
    }

    fun getById(id: String): Rhyme? = allRhymes.find { it.id == id }

    fun getByCategory(category: RhymeCategory): List<Rhyme> =
        allRhymes.filter { it.category == category }

    fun search(query: String): List<Rhyme> {
        val q = query.trim().lowercase()
        if (q.isEmpty()) return allRhymes
        return allRhymes.filter { rhyme ->
            rhyme.title.lowercase().contains(q) ||
                rhyme.lyrics.lowercase().contains(q) ||
                (rhyme.transliteration?.lowercase()?.contains(q) == true) ||
                rhyme.language.lowercase().contains(q) ||
                rhyme.category.displayName.lowercase().contains(q) ||
                rhyme.keywords.any { it.lowercase().contains(q) }
        }
    }
}
