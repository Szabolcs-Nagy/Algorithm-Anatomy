# Big O Notation (Android)

A Jetpack Compose demo app that shows practical Big O examples:

- `O(1)` array index lookup
- `O(log n)` binary search
- `O(n)` linear search
- `O(n log n)` merge sort
- `O(n^2)` bubble sort

## Project layout

- `app/src/main/java/com/coding/bigonotation/algorithms/ComplexityExamples.kt` - sample algorithms
- `app/src/main/java/com/coding/bigonotation/model/BigOExample.kt` - screen data model
- `app/src/main/java/com/coding/bigonotation/ui/BigOScreen.kt` - Compose UI

## Run tests

```bash
./gradlew testDebugUnitTest
```

---

📊 Common Complexities at a Glance

Notation - Name - Resource Growth - Example Logic

O(1) - Constant - None - Accessing an array index

O(logn) - Logarithmic - Very Low - Binary Search

O(n) - Linear - Proportional - For-loop over a list

O(nlogn) - Linearithmic - Moderate - Merge Sort / Quick Sort

O(n2) - Quadratic - High - Nested loops (Bubble Sort)

O(2n) - Exponential - Extreme - Recursive Fibonacci	

---

