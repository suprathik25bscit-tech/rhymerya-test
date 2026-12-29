package com.rhymerya.heritage

import com.rhymerya.heritage.data.model.RhymeCategory
import com.rhymerya.heritage.data.repository.EnglishRhymesData
import com.rhymerya.heritage.data.repository.RhymeRepository
import com.rhymerya.heritage.data.repository.TamilIndianRhymesData
import com.rhymerya.heritage.util.PasswordHasher
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class RhymeryaUnitTests {

    @Test
    fun passwordHasher_verifiesCorrectPasswordAndRejectsWrong() {
        val salt = PasswordHasher.generateSalt()
        val hash = PasswordHasher.hashPassword("Rhymerya123", salt)
        assertTrue(PasswordHasher.verifyPassword("Rhymerya123", salt, hash))
        assertFalse(PasswordHasher.verifyPassword("WrongPass", salt, hash))
    }

    @Test
    fun rhymeRepository_contains10EnglishAnd8TamilIndianRhymes() {
        assertEquals(10, EnglishRhymesData.rhymes.size)
        assertEquals(8, TamilIndianRhymesData.rhymes.size)
        assertEquals(18, RhymeRepository.allRhymes.size)
    }

    @Test
    fun rhymeRepository_searchSupportsEnglishAndTamilUnicode() {
        val starResults = RhymeRepository.search("Twinkle")
        assertTrue(starResults.any { it.id == "en_twinkle" })

        val tamilResults = RhymeRepository.search("நிலா")
        assertTrue(tamilResults.any { it.id == "ta_nila_nila" })
    }

    @Test
    fun rhymeRepository_categoryFilteringWorks() {
        val tamilRhymes = RhymeRepository.getByCategory(RhymeCategory.TAMIL_RHYMES)
        assertTrue(tamilRhymes.isNotEmpty())
        assertNotNull(RhymeRepository.getById("en_twinkle"))
    }
}
