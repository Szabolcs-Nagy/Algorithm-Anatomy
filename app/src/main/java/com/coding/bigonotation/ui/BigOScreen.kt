package com.coding.bigonotation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.coding.bigonotation.algorithms.binarySearch
import com.coding.bigonotation.algorithms.bubbleSort
import com.coding.bigonotation.algorithms.constantLookup
import com.coding.bigonotation.algorithms.linearSearch
import com.coding.bigonotation.algorithms.mergeSort
import com.coding.bigonotation.model.BigOExample
import com.coding.bigonotation.model.ExampleType
import com.coding.bigonotation.model.bigOExamples
import com.coding.bigonotation.ui.theme.AlgorithmAnatomyTheme

@Composable
fun BigOScreen(modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Big O Notation Examples",
                style = MaterialTheme.typography.headlineSmall
            )
        }
        item {
            Text(
                text = "Each card shows a typical algorithm and sample result.",
                style = MaterialTheme.typography.bodyMedium
            )
        }
        items(bigOExamples) { example ->
            ComplexityCard(example = example)
        }
    }
}

@Composable
private fun ComplexityCard(example: BigOExample) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = example.complexity,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = example.title,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = example.description,
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Input: ${example.sampleData}",
                style = MaterialTheme.typography.bodySmall
            )
            Text(
                text = "Output: ${exampleOutput(example)}",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

private fun exampleOutput(example: BigOExample): String {
    return when (example.type) {
        ExampleType.CONSTANT -> {
            val value = constantLookup(example.sampleData, example.sampleIndex)
            "value at index ${example.sampleIndex} is $value"
        }

        ExampleType.LOGARITHMIC -> {
            val target = example.sampleTarget ?: return "missing target"
            val index = binarySearch(example.sampleData, target)
            "target $target found at index $index"
        }

        ExampleType.LINEAR -> {
            val target = example.sampleTarget ?: return "missing target"
            val index = linearSearch(example.sampleData, target)
            "target $target found at index $index"
        }

        ExampleType.LINEARITHMIC -> mergeSort(example.sampleData).toString()
        ExampleType.QUADRATIC -> bubbleSort(example.sampleData).toString()
    }
}

@Preview(showBackground = true)
@Composable
private fun BigOScreenPreview() {
    AlgorithmAnatomyTheme {
        BigOScreen()
    }
}

