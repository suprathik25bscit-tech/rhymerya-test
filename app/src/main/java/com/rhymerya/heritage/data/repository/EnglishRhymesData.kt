package com.rhymerya.heritage.data.repository

import com.rhymerya.heritage.data.model.IllustrationTheme
import com.rhymerya.heritage.data.model.Rhyme
import com.rhymerya.heritage.data.model.RhymeCategory

object EnglishRhymesData {
    val rhymes: List<Rhyme> = listOf(
        Rhyme(
            id = "en_twinkle",
            title = "Twinkle, Twinkle, Little Star",
            language = "English",
            category = RhymeCategory.ENGLISH_NURSERY,
            lyrics = """
                Twinkle, twinkle, little star,
                How I wonder what you are!
                Up above the world so high,
                Like a diamond in the sky.
            """.trimIndent(),
            meaning = "A gentle lullaby expressing a child's wonder at the glowing stars in the night sky.",
            origin = "Adapted from the poem 'The Star' by Jane Taylor, published in 1806 in England (Public Domain).",
            culturalImportance = "One of the earliest rhymes taught to children worldwide, encouraging curiosity about astronomy and the night sky.",
            keywords = listOf("star", "sky", "night", "diamond", "lullaby"),
            sourceReference = "Jane Taylor, Rhymes for the Nursery (1806)",
            illustration = IllustrationTheme.STARS,
            audioFreqHz = 523.25
        ),
        Rhyme(
            id = "en_baa_baa",
            title = "Baa, Baa, Black Sheep",
            language = "English",
            category = RhymeCategory.ENGLISH_NURSERY,
            lyrics = """
                Baa, baa, black sheep, have you any wool?
                Yes sir, yes sir, three bags full;
                One for the master, and one for the dame,
                And one for the little boy who lives down the lane.
            """.trimIndent(),
            meaning = "A playful counting rhyme about sharing wool fairly with everyone in the community.",
            origin = "First printed in Tommy Thumb's Pretty Song Book, c. 1744, England (Public Domain).",
            culturalImportance = "Teaches early counting, sharing, and rural textile traditions.",
            keywords = listOf("sheep", "wool", "farm", "sharing", "counting"),
            sourceReference = "Tommy Thumb's Pretty Song Book (c. 1744)",
            illustration = IllustrationTheme.FARM,
            audioFreqHz = 440.0
        ),
        Rhyme(
            id = "en_humpty_dumpty",
            title = "Humpty Dumpty",
            language = "English",
            category = RhymeCategory.ENGLISH_NURSERY,
            lyrics = """
                Humpty Dumpty sat on a wall,
                Humpty Dumpty had a great fall.
                All the king's horses and all the king's men
                Couldn't put Humpty together again.
            """.trimIndent(),
            meaning = "A classic riddle rhyme about an egg that cannot be repaired once broken.",
            origin = "First recorded in Samuel Arnold's Juvenile Amusements (1797), England (Public Domain).",
            culturalImportance = "Introduces cause-and-effect and riddle-solving in early childhood.",
            keywords = listOf("wall", "fall", "egg", "riddle", "king"),
            sourceReference = "Samuel Arnold, Juvenile Amusements (1797)",
            illustration = IllustrationTheme.SCHOOL,
            audioFreqHz = 392.0
        ),
        Rhyme(
            id = "en_jack_and_jill",
            title = "Jack and Jill",
            language = "English",
            category = RhymeCategory.ENGLISH_NURSERY,
            lyrics = """
                Jack and Jill went up the hill
                To fetch a pail of water;
                Jack fell down and broke his crown,
                And Jill came tumbling after.
            """.trimIndent(),
            meaning = "Two friends climb a hill to fetch water, learning to be careful on steep paths.",
            origin = "Traditional 18th-century English rhyme, Mother Goose's Melody (c. 1765, Public Domain).",
            culturalImportance = "Reflects everyday village life and teaches caution and friendship.",
            keywords = listOf("hill", "water", "pail", "friends"),
            sourceReference = "Mother Goose's Melody (c. 1765)",
            illustration = IllustrationTheme.NATURE,
            audioFreqHz = 493.88
        ),
        Rhyme(
            id = "en_hickory_dickory",
            title = "Hickory Dickory Dock",
            language = "English",
            category = RhymeCategory.EDUCATIONAL_RHYMES,
            lyrics = """
                Hickory, dickory, dock,
                The mouse ran up the clock.
                The clock struck one,
                The mouse ran down,
                Hickory, dickory, dock.
            """.trimIndent(),
            meaning = "A rhythmic counting rhyme about a tiny mouse startled by a chiming clock.",
            origin = "Tommy Thumb's Pretty Song Book (1744), England (Public Domain).",
            culturalImportance = "Helps children learn numbers, rhythm, and telling time.",
            keywords = listOf("clock", "mouse", "time", "counting"),
            sourceReference = "Tommy Thumb's Pretty Song Book (1744)",
            illustration = IllustrationTheme.ANIMALS,
            audioFreqHz = 587.33
        ),
        Rhyme(
            id = "en_mary_lamb",
            title = "Mary Had a Little Lamb",
            language = "English",
            category = RhymeCategory.ENGLISH_NURSERY,
            lyrics = """
                Mary had a little lamb,
                Its fleece was white as snow;
                And everywhere that Mary went,
                The lamb was sure to go.
            """.trimIndent(),
            meaning = "A heartwarming story about the loyal bond between a child and her pet lamb.",
            origin = "Written by Sarah Josepha Hale, 1830, USA (Public Domain).",
            culturalImportance = "Celebrates kindness to animals and gentle companionship.",
            keywords = listOf("lamb", "mary", "kindness", "animals"),
            sourceReference = "Sarah Josepha Hale, Poems for Our Children (1830)",
            illustration = IllustrationTheme.ANIMALS,
            audioFreqHz = 466.16
        ),
        Rhyme(
            id = "en_old_macdonald",
            title = "Old MacDonald Had a Farm",
            language = "English",
            category = RhymeCategory.ENGLISH_NURSERY,
            lyrics = """
                Old MacDonald had a farm, E-I-E-I-O!
                And on his farm he had a cow, E-I-E-I-O!
                With a moo-moo here and a moo-moo there,
                Here a moo, there a moo, everywhere a moo-moo.
            """.trimIndent(),
            meaning = "An interactive song introducing farm animals and their sounds.",
            origin = "Traditional folk song, 1917 Tommy's Tunes (Public Domain).",
            culturalImportance = "Develops phonetic awareness and animal recognition.",
            keywords = listOf("farm", "cow", "animals", "sounds"),
            sourceReference = "Tommy's Tunes (1917)",
            illustration = IllustrationTheme.FARM,
            audioFreqHz = 440.0
        ),
        Rhyme(
            id = "en_row_boat",
            title = "Row, Row, Row Your Boat",
            language = "English",
            category = RhymeCategory.NATURE_RHYMES,
            lyrics = """
                Row, row, row your boat,
                Gently down the stream.
                Merrily, merrily, merrily, merrily,
                Life is but a dream.
            """.trimIndent(),
            meaning = "A peaceful song about gliding calmly along a river.",
            origin = "Eliphalet Oram Lyte, 1881, USA (Public Domain).",
            culturalImportance = "Teaches harmony, rhythm, and singing in rounds.",
            keywords = listOf("boat", "stream", "river", "calm"),
            sourceReference = "The Franklin Square Song Collection (1881)",
            illustration = IllustrationTheme.RIVER,
            audioFreqHz = 523.25
        ),
        Rhyme(
            id = "en_rain_rain",
            title = "Rain, Rain, Go Away",
            language = "English",
            category = RhymeCategory.NATURE_RHYMES,
            lyrics = """
                Rain, rain, go away,
                Come again another day.
                Little children want to play,
                Rain, rain, go away.
            """.trimIndent(),
            meaning = "A cheerful chant sung by children hoping for sunny weather to play outside.",
            origin = "Traditional English rhyme recorded by James Orchard Halliwell, 1849 (Public Domain).",
            culturalImportance = "Connects children with weather patterns and outdoor play.",
            keywords = listOf("rain", "weather", "play", "nature"),
            sourceReference = "J.O. Halliwell, Popular Rhymes and Nursery Tales (1849)",
            illustration = IllustrationTheme.RAIN,
            audioFreqHz = 493.88
        ),
        Rhyme(
            id = "en_london_bridge",
            title = "London Bridge Is Falling Down",
            language = "English",
            category = RhymeCategory.ENGLISH_NURSERY,
            lyrics = """
                London Bridge is falling down,
                Falling down, falling down.
                London Bridge is falling down,
                My fair lady.
            """.trimIndent(),
            meaning = "A traditional singing game about building and maintaining a famous bridge.",
            origin = "First printed in Tommy Thumb's Pretty Song Book, 1744 (Public Domain).",
            culturalImportance = "Preserves historical memory through cooperative group play.",
            keywords = listOf("bridge", "game", "history", "music"),
            sourceReference = "Tommy Thumb's Pretty Song Book (1744)",
            illustration = IllustrationTheme.RIVER,
            audioFreqHz = 392.0
        )
    )
}
