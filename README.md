# Quickselect in Java

Find the kth-smallest or kth-largest integer in an array. Ranks start at one and duplicates occupy separate ranks. Both methods rearrange the input in place. Pass a clone if you need to preserve the original order. An invalid rank, including any rank in an empty array, throws IllegalArgumentException.

## Three-way partition

Choose a uniformly random pivot from the active range. Partition that range into values below the pivot, values equal to it, and values above it. If the target index falls in the equal block, return the pivot. Otherwise continue only in the block containing the target.

For example, with input `[7, 2, 5, 2, 9, 4]` and pivot 5, three values are smaller and one equals 5. That makes 5 the fourth-smallest value. A search for the second-smallest continues among 2, 2, and 4.

## Big O complexity

| Expected time | Worst-case time | Auxiliary space |
| --- | --- | --- |
| O(n) | O(n²) | O(1) |

Each partition scans the active range once. Random pivots give linear expected total work. Repeatedly choosing an extreme pivot on distinct values can discard only one element per pass, leading to quadratic time. The iterative implementation uses constant extra space. An all-equal array finishes in one pass.

## Run

```sh
javac Quickselect.java
java Quickselect
```

Expected output for the second-smallest and second-largest values

```text
2
7
```
