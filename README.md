# Maximum Frequency Stack in Kotlin

Record the order in which pushes reached each frequency. Popping the highest level chooses the most frequent value and breaks ties by recency.

## Big O complexity

Push takes O(1) expected amortized time and pop takes O(1) expected time. Logical space is O(n) for n remaining pushes.

## Run the example and tests

```sh
kotlinc Solution.kt Tests.kt -d example.jar
kotlin -classpath example.jar SolutionKt
kotlin -classpath example.jar Tests
```

Example output

```text
[5, 7]
```
