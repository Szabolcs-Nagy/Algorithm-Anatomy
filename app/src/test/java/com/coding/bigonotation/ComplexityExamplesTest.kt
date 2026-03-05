package com.coding.bigonotation

import com.coding.bigonotation.algorithms.binarySearch
import com.coding.bigonotation.algorithms.bubbleSort
import com.coding.bigonotation.algorithms.constantLookup
import com.coding.bigonotation.algorithms.linearSearch
import com.coding.bigonotation.algorithms.mergeSort
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ComplexityExamplesTest {

    @Test
    fun constantLookup_returnsElementAtIndex() {
        val result = constantLookup(listOf(2, 4, 6, 8), 2)
        assertEquals(6, result)
    }

    @Test
    fun constantLookup_returnsNullForOutOfBounds() {
        val result = constantLookup(listOf(2, 4, 6, 8), 10)
        assertNull(result)
    }

    @Test
    fun binarySearch_returnsCorrectIndex() {
        val result = binarySearch(listOf(1, 3, 5, 7, 9, 11), 7)
        assertEquals(3, result)
    }

    @Test
    fun binarySearch_returnsNullWhenMissing() {
        val result = binarySearch(listOf(1, 3, 5, 7, 9, 11), 8)
        assertNull(result)
    }

    @Test
    fun linearSearch_returnsCorrectIndex() {
        val result = linearSearch(listOf(9, 1, 4, 6), 6)
        assertEquals(3, result)
    }

    @Test
    fun mergeSort_returnsSortedList() {
        val result = mergeSort(listOf(8, 3, 5, 1, 9, 6))
        assertEquals(listOf(1, 3, 5, 6, 8, 9), result)
    }

    @Test
    fun bubbleSort_returnsSortedList() {
        val result = bubbleSort(listOf(5, 1, 4, 2, 8))
        assertEquals(listOf(1, 2, 4, 5, 8), result)
    }
}

