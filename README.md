#  Kadane’s Algorithm — Assignment 2 (Pair 3)



##  Project Overview

This project was completed as part of the *Design and Analysis of Algorithms* course.  
I implemented **Kadane’s Algorithm** to find the maximum subarray sum and developed additional tools to measure its performance and complexity.

The algorithm performs a single linear pass through the input array, maintaining two variables:  
`maxEndingHere` and `maxSoFar`.  
At each step, it decides whether to extend the current subarray or start a new one.  
The implementation also keeps track of the start and end indices of the maximum subarray.

Edge cases such as empty or all-negative arrays are properly handled with exceptions or correct returns.

---

##  Complexity Analysis

- **Time Complexity:** Θ(n) — the algorithm processes each element exactly once.
- **Space Complexity:** O(1) — only a few scalar variables are used.

Both theoretical and experimental results confirm linear time complexity.

---

##  Testing

I created a full set of **JUnit 5** unit tests that verify the algorithm across multiple scenarios:
- Single-element arrays
- Arrays with all negative values
- Mixed positive and negative elements
- Empty arrays

All tests pass successfully, confirming the correctness and stability of the implementation.


##  Benchmarking and Performance Tracking

To analyze runtime performance, I developed a **BenchmarkRunner** class and a custom `PerformanceTracker`.  
The system records the number of operations, comparisons, and array accesses, then exports the results to `.csv` files.

Example benchmark results show clear linear growth in runtime with respect to input size, matching the expected Θ(n) behavior.


##  Project Structure and Git

The project is organized using **Maven** with the following structure:
- `algorithms/` — main implementation of Kadane’s Algorithm
- `metrics/` — performance tracking utilities
- `cli/` — command-line benchmark runner
- `test/` — JUnit 5 tests

Version control was handled via **Git and GitHub**, with meaningful commits and a clean repository setup.



## Conclusion

This assignment demonstrates a correct, efficient, and well-documented implementation of Kadane’s Algorithm.  
All requirements — including theoretical analysis, empirical validation, testing, and proper repository management — have been met in full.  
The algorithm performs as expected, confirming both its correctness and linear time complexity.

