package com.example

import com.example.data.book.CheiroCompoundNumbers
import com.example.data.book.CheiroSingleNumbers
import com.example.domain.engine.CheiroCalculator
import com.example.domain.model.AffinityLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun chaldeanNameCalculationMatchesCheiroTable() {
        // CHEIRO -> C(3)+H(5)+E(5)+I(1)+R(2)+O(7) = 23 -> 5
        val calc = CheiroCalculator.calculateNameNumber("CHEIRO")
        assertNotNull(calc)
        assertEquals(23, calc?.compoundTotal)
        assertEquals(5, calc?.singleNumber)
    }

    @Test
    fun psychicAndFadicNumbersReduceAccurately() {
        // 10/12/1815 -> Psychic = 1 (from 10), Fadic = 1+0+1+2+1+8+1+5 = 19 -> 1+9 = 10 -> 1
        val reading = CheiroCalculator.calculateReading(10, 12, 1815, "Ada Lovelace")
        assertEquals(1, reading.psychicSingle)
        assertEquals(10, reading.psychicCompound)
        assertEquals(19, reading.lifePathCompound)
        assertEquals(1, reading.lifePathSingle)
    }

    @Test
    fun allSingleAndCompoundBookEntriesExistWithExactBorrowingKeys() {
        assertEquals(9, CheiroSingleNumbers.all.size)
        assertEquals(43, CheiroCompoundNumbers.all.size)
        assertEquals(24, CheiroCompoundNumbers.findExact(33)?.borrowedFrom)
        assertEquals(null, CheiroCompoundNumbers.findExact(37)?.borrowedFrom)
        assertEquals(null, CheiroCompoundNumbers.findExact(43)?.borrowedFrom)
        assertEquals(null, CheiroCompoundNumbers.findExact(51)?.borrowedFrom)
        assertEquals(43, CheiroCompoundNumbers.findExact(52)?.borrowedFrom)
    }

    @Test
    fun compoundNumbersAbove52NormalizeIntoBookRange() {
        val mapped = CheiroCalculator.normalizeCompoundForBook(68) // 6+8 = 14
        assertEquals(14, mapped)
        val derived = CheiroCompoundNumbers.getOrDerive(68)
        assertTrue(derived.number == 68)
        assertEquals(5, derived.rootNumber)
    }

    @Test
    fun cheiroPlanetaryCompatibilityMatchesBookRules() {
        assertEquals(AffinityLevel.HARMONIOUS, CheiroCalculator.evaluateAffinity(1, 2))
        assertEquals(AffinityLevel.CHALLENGING, CheiroCalculator.evaluateAffinity(1, 8))
        assertEquals(AffinityLevel.HARMONIOUS, CheiroCalculator.evaluateAffinity(3, 6))
    }
}
