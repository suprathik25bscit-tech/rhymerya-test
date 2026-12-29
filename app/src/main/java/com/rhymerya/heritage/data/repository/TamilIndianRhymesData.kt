package com.rhymerya.heritage.data.repository

import com.rhymerya.heritage.data.model.IllustrationTheme
import com.rhymerya.heritage.data.model.Rhyme
import com.rhymerya.heritage.data.model.RhymeCategory

object TamilIndianRhymesData {
    val rhymes: List<Rhyme> = listOf(
        Rhyme(
            id = "ta_nila_nila",
            title = "நிலா நிலா ஓடி வா (Nila Nila Odi Vaa)",
            language = "Tamil",
            category = RhymeCategory.TAMIL_RHYMES,
            lyrics = """
                நிலா நிலா ஓடி வா,
                நில்லாமல் ஓடி வா!
                மலை மீது ஏறி வா,
                மல்லிகைப் பூ கொண்டு வா!
            """.trimIndent(),
            transliteration = """
                Nila nila odi vaa,
                Nillaamal odi vaa!
                Malai meedhu yeri vaa,
                Malligai poo kondu vaa!
            """.trimIndent(),
            meaning = "Little moon, come running without stopping; climb over the hill and bring fragrant jasmine flowers.",
            origin = "Traditional Tamil oral lullaby passed down across generations in Tamil Nadu.",
            culturalImportance = "Celebrates the bond between children, the evening moon, and jasmine flowers in Tamil households.",
            keywords = listOf("நிலா", "moon", "jasmine", "tamil", "lullaby"),
            sourceReference = "Traditional Tamil Oral Folk Heritage",
            illustration = IllustrationTheme.MOON,
            audioFreqHz = 523.25
        ),
        Rhyme(
            id = "ta_kai_veesamma",
            title = "கை வீசம்மா கை வீசு (Kai Veesamma Kai Veesu)",
            language = "Tamil",
            category = RhymeCategory.TAMIL_RHYMES,
            lyrics = """
                கை வீசம்மா கை வீசு,
                பள்ளிக்குப் போகலாம் கை வீசு!
                பாடம் படிக்கலாம் கை வீசு,
                பண்புடன் வாழலாம் கை வீசு!
            """.trimIndent(),
            transliteration = """
                Kai veesamma kai veesu,
                Pallikku pogalaam kai veesu!
                Paadam padikkalaam kai veesu,
                Panbudan vaazhalaam kai veesu!
            """.trimIndent(),
            meaning = "Swing your arms happily! Let us walk to school, study our lessons, and live with kindness and grace.",
            origin = "Traditional Tamil action rhyme encouraging joyful learning.",
            culturalImportance = "Instills enthusiasm for education and good character (panbu) in young children.",
            keywords = listOf("கை", "school", "education", "tamil", "action"),
            sourceReference = "Traditional Tamil Children's Oral Verse",
            illustration = IllustrationTheme.SCHOOL,
            audioFreqHz = 440.0
        ),
        Rhyme(
            id = "ta_aathichoodi",
            title = "ஆத்திசூடி – அறம் செய விரும்பு (Aathichoodi)",
            language = "Tamil",
            category = RhymeCategory.EDUCATIONAL_RHYMES,
            lyrics = """
                அறம் செய விரும்பு,
                ஆறுவது சினம்.
                இயல்வது கரவேல்,
                ஈவது விலக்கேல்.
            """.trimIndent(),
            transliteration = """
                Aram seya virumbu,
                Aaruvadhu sinam.
                Iyalvadhu karavel,
                Eevadhu vilakkel.
            """.trimIndent(),
            meaning = "Desire to do good deeds; calm your anger; share what you can; never stop giving to those in need.",
            origin = "Composed by the revered Tamil poet Avvaiyar (12th century CE, Public Domain).",
            culturalImportance = "A cornerstone of Tamil moral education, teaching ethics in simple two-word verses.",
            keywords = listOf("அறம்", "avvaiyar", "ethics", "tamil", "wisdom"),
            sourceReference = "Avvaiyar, Aathichoodi (12th Century CE)",
            illustration = IllustrationTheme.SCHOOL,
            audioFreqHz = 392.0
        ),
        Rhyme(
            id = "ta_kakkai_kuruvi",
            title = "காக்கை குருவி (Kakkai Kuruvi)",
            language = "Tamil",
            category = RhymeCategory.NATURE_RHYMES,
            lyrics = """
                காக்கை குருவி எங்கள் சாதி,
                நீள் கடலும் மலையும் எங்கள் கூட்டம்!
                நோக்கும் திசையெல்லாம் நாமன்றி வேறில்லை,
                நோக்க நோக்கக் களியாட்டம்!
            """.trimIndent(),
            transliteration = """
                Kakkai kuruvi engal jaadhi,
                Neel kadalum malaiyum engal koottam!
                Nokkum dhisaiyellaam naamandri verillai,
                Nokka nokka kaliyaattam!
            """.trimIndent(),
            meaning = "The crow and the sparrow are our kin; the vast ocean and mountains are our family—everywhere we look is joy.",
            origin = "Subramania Bharati (Bharathiyar), early 20th century (Public Domain).",
            culturalImportance = "Teaches ecological harmony and universal kinship with all living creatures.",
            keywords = listOf("காக்கை", "bharathiyar", "nature", "birds", "unity"),
            sourceReference = "Subramania Bharati, Paapa Paattu (Public Domain)",
            illustration = IllustrationTheme.NATURE,
            audioFreqHz = 493.88
        ),
        Rhyme(
            id = "ta_pongal_folk",
            title = "பொங்கலோ பொங்கல் (Pongalo Pongal)",
            language = "Tamil",
            category = RhymeCategory.FOLK_SONGS,
            lyrics = """
                தை பிறந்தால் வழி பிறக்கும்,
                பொங்கலோ பொங்கல்!
                வயல் எல்லாம் கதிர் விளையும்,
                பொங்கலோ பொங்கல்!
            """.trimIndent(),
            transliteration = """
                Thai pirandhaal vazhi pirakkum,
                Pongalo Pongal!
                Vayal ellaam kadhir vilaiyum,
                Pongalo Pongal!
            """.trimIndent(),
            meaning = "With the arrival of Thai month, new paths open; golden harvests fill the fields—Pongalo Pongal!",
            origin = "Traditional Tamil harvest festival chant.",
            culturalImportance = "Celebrates gratitude to farmers, cattle, and the sun during Pongal.",
            keywords = listOf("பொங்கல்", "harvest", "festival", "tamil", "farm"),
            sourceReference = "Traditional Tamil Harvest Folk Chant",
            illustration = IllustrationTheme.FESTIVAL,
            audioFreqHz = 587.33
        ),
        Rhyme(
            id = "in_machli_jal",
            title = "मछली जल की रानी है (Machli Jal Ki Rani Hai)",
            language = "Hindi / Indian",
            category = RhymeCategory.INDIAN_HERITAGE,
            lyrics = """
                मछली जल की रानी है,
                जीवन उसका पानी है।
                हाथ लगाओ तो डर जाएगी,
                बाहर निकालो तो मर जाएगी।
            """.trimIndent(),
            transliteration = """
                Machli jal ki rani hai,
                Jeevan uska paani hai.
                Haath lagao toh dar jayegi,
                Baahar nikaalo toh mar jayegi.
            """.trimIndent(),
            meaning = "The fish is the queen of the water; water is her life. Touch her gently and she gets scared; take her out and she cannot survive.",
            origin = "Traditional Indian Hindi children's rhyme.",
            culturalImportance = "Teaches empathy for aquatic life and respect for nature's habitats.",
            keywords = listOf("fish", "water", "indian", "hindi", "nature"),
            sourceReference = "Traditional Indian Children's Oral Verse",
            illustration = IllustrationTheme.RIVER,
            audioFreqHz = 440.0
        ),
        Rhyme(
            id = "in_chanda_mama",
            title = "चंदा मामा दूर के (Chanda Mama Door Ke)",
            language = "Hindi / Indian",
            category = RhymeCategory.INDIAN_HERITAGE,
            lyrics = """
                चंदा मामा दूर के,
                पुए पकाएं बूर के।
                आप खाएं थाली में,
                मुन्ने को दें प्याली में।
            """.trimIndent(),
            transliteration = """
                Chanda mama door ke,
                Puye pakayen boor ke.
                Aap khayen thaali mein,
                Munne ko dein pyaali mein.
            """.trimIndent(),
            meaning = "Uncle Moon from afar cooks sweet treats—eating from a big plate and sharing a little bowl with the baby.",
            origin = "Classic Indian lullaby sung across North and Central India.",
            culturalImportance = "Reflects the affectionate Indian tradition of calling the moon 'Mama' (maternal uncle).",
            keywords = listOf("moon", "lullaby", "indian", "family", "festival"),
            sourceReference = "Traditional Indian Folk Lullaby",
            illustration = IllustrationTheme.FAMILY,
            audioFreqHz = 523.25
        ),
        Rhyme(
            id = "ta_kummi_folk",
            title = "கும்மிப் பாட்டு (Kummi Paattu)",
            language = "Tamil",
            category = RhymeCategory.FOLK_SONGS,
            lyrics = """
                கும்மியடி தமிழ் நாடு முழுதும்,
                குலுங்கிடக் கைகொட்டிக் கும்மியடி!
                நம்மைப் பிடித்த பிசாசுகள் போயின,
                நன்மை கண்டோமென்று கும்மியடி!
            """.trimIndent(),
            transliteration = """
                Kummiyadi Tamil naadu muzhudhum,
                Kulungida kaikottik kummiyadi!
                Nammai piditha pisaasugal poyina,
                Nanmai kandomendru kummiyadi!
            """.trimIndent(),
            meaning = "Clap your hands and dance the Kummi across Tamil land, celebrating goodness and joy together.",
            origin = "Traditional Tamil Kummi folk dance song.",
            culturalImportance = "Preserves rhythmic community circle-dancing and celebratory folk music.",
            keywords = listOf("கும்மி", "dance", "folk", "tamil", "celebration"),
            sourceReference = "Traditional Tamil Kummi Folk Heritage",
            illustration = IllustrationTheme.FESTIVAL,
            audioFreqHz = 466.16
        )
    )
}
