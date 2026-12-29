package com.rhymerya.heritage.data.model

enum class RhymeCategory(val displayName: String, val tamilName: String) {
    TAMIL_RHYMES("Tamil Rhymes", "தமிழ் பாடல்கள்"),
    ENGLISH_NURSERY("English Nursery Rhymes", "ஆங்கிலப் பாடல்கள்"),
    INDIAN_HERITAGE("Indian Heritage", "இந்திய பாரம்பரியம்"),
    FOLK_SONGS("Folk Songs", "நாட்டுப்புறப் பாடல்கள்"),
    NATURE_RHYMES("Nature Rhymes", "இயற்கைப் பாடல்கள்"),
    EDUCATIONAL_RHYMES("Educational Rhymes", "கல்விப் பாடல்கள்")
}

enum class IllustrationTheme {
    STARS, RAIN, FARM, MOON, NATURE, FAMILY, FESTIVAL, ANIMALS, RIVER, SCHOOL
}

data class Rhyme(
    val id: String,
    val title: String,
    val language: String,
    val category: RhymeCategory,
    val lyrics: String,
    val transliteration: String? = null,
    val meaning: String,
    val origin: String,
    val culturalImportance: String,
    val keywords: List<String>,
    val sourceReference: String,
    val illustration: IllustrationTheme,
    val audioFreqHz: Double = 440.0
)
