package com.coding.bigonotation.model

enum class ExampleType {
    CONSTANT,
    LOGARITHMIC,
    LINEAR,
    LINEARITHMIC,
    QUADRATIC
}

data class BigOExample(
    val complexity: String,
    val title: String,
    val description: String,
    val sampleData: List<Int>,
    val sampleTarget: Int? = null,
    val sampleIndex: Int = 0,
    val type: ExampleType
)

val bigOExamples = listOf(
    BigOExample(
        complexity = "O(1)",
        title = "Array Index Lookup",
        description = "Directly reading a value from a known index takes constant time.",
        sampleData = listOf(5, 10, 15, 20, 25),
        sampleIndex = 3,
        type = ExampleType.CONSTANT
    ),
    BigOExample(
        complexity = "O(log n)",
        title = "Binary Search",
        description = "Halves the search space in each step on sorted data.",
        sampleData = listOf(1, 3, 5, 7, 9, 11, 13, 15),
        sampleTarget = 11,
        type = ExampleType.LOGARITHMIC
    ),
    BigOExample(
        complexity = "O(n)",
        title = "Linear Search",
        description = "Scans items one by one until the target is found.",
        sampleData = listOf(9, 4, 7, 1, 6),
        sampleTarget = 6,
        type = ExampleType.LINEAR
    ),
    BigOExample(
        complexity = "O(n log n)",
        title = "Merge Sort",
        description = "Recursively splits and merges data into sorted order.",
        sampleData = listOf(8, 3, 5, 1, 9, 6),
        type = ExampleType.LINEARITHMIC
    ),
    BigOExample(
        complexity = "O(n^2)",
        title = "Bubble Sort",
        description = "Compares neighboring elements repeatedly with nested loops.",
        sampleData = listOf(5, 1, 4, 2, 8),
        type = ExampleType.QUADRATIC
    )
)

