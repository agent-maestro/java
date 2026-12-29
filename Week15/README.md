# Week 15 - Linked Lists and Recursion

## Author

Arturo Almaguer

## Overview

This project implements custom generic data structures and recursive algorithms in Java without using built-in collection classes. It includes:

- **`SinglyLinkedList<T>`**: A generic singly linked list supporting `addFirst`, `addLast`, `removeFirst`, `removeLast`, `get`, `size`, `sizeIterative`, `toString`, and recursive implementations of `sizeRecursive`, `contains`, `findMiddle`, and in-place `reverse`.
- **`DoublyLinkedList<T>`**: A generic doubly linked list supporting bidirectional traversal (`printBackward`), optimized `get`, `addAt`, `removeAt`, and O(1) operations at both ends (`addFirst`, `addLast`, `removeFirst`, `removeLast`).
- **`Recursion`**: Standalone recursive utilities for standard Fibonacci, memoized Fibonacci, and the Tower of Hanoi puzzle.
- **`Main`**: A test driver demonstrating all list operations, recursive methods, and exception handling.

## Data Structure Trade-offs

A singly linked list stores only one link (`next`) per node, giving it lower memory overhead than a doubly linked list while still supporting O(1) insertions and removals at the head (and O(1) appends with a `tail` reference). By storing an additional backward reference (`prev`) in each node, a doubly linked list enables backward traversal, reduces the maximum indexed traversal distance by approximately half, and improves `removeLast()` from O(n) to O(1). In contrast, Java's `ArrayList` stores a contiguous array of object references (while the actual objects may reside elsewhere in memory), allowing direct O(1) access by index rather than O(n) node-by-node traversal. However, `ArrayList` trades away fast front-of-list modifications, because inserting or removing near the beginning requires shifting subsequent references in O(n) time, whereas linked lists only reassign a few references once the target node is reached. In practice, an `ArrayList` is ideal for frequent random lookups, a singly linked list fits memory-constrained queues or stacks, and a doubly linked list is best when frequent insertions and deletions happen at both ends—or in the middle, where updating links is O(1) once the relevant node is located (even though finding it by index remains O(n)).

## How to Run

### Using IntelliJ IDEA

1. Open the `LinkedListsAndRecursion` project in IntelliJ IDEA.
2. Open `src/Main.java`.
3. Click the green **Run** button next to the `main` method (or press `Shift + F10`).

### Using the Command Line

From the project root directory:

```bash
javac src/*.java
java -cp src Main
```

## AI Assistance Disclosure

AI assistance was used throughout this assignment for conceptual explanations, step-by-step algorithm guidance, knowledge checks, code reviews, and designing test cases.