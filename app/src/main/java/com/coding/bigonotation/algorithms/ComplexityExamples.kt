package com.coding.bigonotation.algorithms

fun constantLookup(numbers: List<Int>, index: Int): Int? = numbers.getOrNull(index)

fun binarySearch(sortedNumbers: List<Int>, target: Int): Int? {
    var low = 0
    var high = sortedNumbers.lastIndex

    while (low <= high) {
        val middle = low + (high - low) / 2
        when {
            sortedNumbers[middle] == target -> return middle
            sortedNumbers[middle] < target -> low = middle + 1
            else -> high = middle - 1
        }
    }

    return null
}

fun linearSearch(numbers: List<Int>, target: Int): Int? {
    val index = numbers.indexOfFirst { it == target }
    return if (index >= 0) index else null
}

fun mergeSort(numbers: List<Int>): List<Int> {
    if (numbers.size <= 1) return numbers

    val middle = numbers.size / 2
    val left = mergeSort(numbers.subList(0, middle))
    val right = mergeSort(numbers.subList(middle, numbers.size))

    return merge(left, right)
}

private fun merge(left: List<Int>, right: List<Int>): List<Int> {
    val merged = mutableListOf<Int>()
    var leftIndex = 0
    var rightIndex = 0

    while (leftIndex < left.size && rightIndex < right.size) {
        if (left[leftIndex] <= right[rightIndex]) {
            merged.add(left[leftIndex])
            leftIndex++
        } else {
            merged.add(right[rightIndex])
            rightIndex++
        }
    }

    if (leftIndex < left.size) {
        merged.addAll(left.subList(leftIndex, left.size))
    }
    if (rightIndex < right.size) {
        merged.addAll(right.subList(rightIndex, right.size))
    }

    return merged
}

fun bubbleSort(numbers: List<Int>): List<Int> {
    val result = numbers.toMutableList()
    for (i in 0 until result.size) {
        for (j in 0 until result.size - i - 1) {
            if (result[j] > result[j + 1]) {
                val temp = result[j]
                result[j] = result[j + 1]
                result[j + 1] = temp
            }
        }
    }
    return result
}

