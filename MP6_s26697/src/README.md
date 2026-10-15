# Knapsack Problem Solver

A Java implementation of the **0/1 Knapsack Problem** using bitwise operations to represent item selection.

## Overview

The program searches for the combination of items that maximizes total value without exceeding the knapsack's weight capacity.

Each possible combination is represented by a bitmask, where each bit indicates whether a particular item is included. The solution uses exhaustive search to evaluate all possible combinations and tracks the best valid result found.

## Implementation

- **Bitwise operations** — use bit shifts and bit masking to determine which items belong to each combination.
- **Exhaustive search** — enumerate all \(2^n\) possible item combinations.
- **Constraint validation** — reject combinations exceeding the knapsack's capacity.
- **Best-solution tracking** — update the selected-item vector whenever a better valid combination is found.
- **File-based input** — read the knapsack capacity, item weights, and item values from a text file.

## Technologies

- Java
- Bitwise operations
- File I/O

## Input Format

The program reads input from a text file passed as a command-line argument.

The file contains three lines:

1. Knapsack capacity and number of items, separated by a space.
2. Item weights, separated by commas.
3. Item values, separated by commas.

Example:

```text
10 4
2,3,4,5
3,4,5,8
```

## How to Run

Compile the source files:

```bash
javac Main.java Item.java vector.java
```

Run the program with an input file:

```bash
java Main input.txt
```

Replace `input.txt` with the path to your input file.

## Complexity

The algorithm evaluates all possible subsets of \(n\) items. Its time complexity is **O(n · 2ⁿ)**, with **O(n)** additional space for storing the items and the current best selection.

## Project Scope

This project demonstrates a brute-force approach to combinatorial optimization, with bitwise operations used to efficiently represent and inspect candidate solutions.