# 2D Matrix Largest Element Locator

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Topic](https://img.shields.io/badge/Topic-2D%20Arrays-0969DA?style=for-the-badge)

A **Java** utility that scans a user-defined two-dimensional floating-point matrix and returns the exact `(row, column)` index of its largest element.

## Overview
- **Single-Pass Matrix Scan:** Traverses an $R \times C$ matrix in optimal $O(R \times C)$ time and $O(1)$ extra space.
- **Modular Design:** Encapsulates search logic inside `locateLargest(double[][])` returning a structured index pair.

## Run Locally
    javac LocateLargestInMatrix.java
    java LocateLargestInMatrix
