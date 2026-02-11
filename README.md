# Linked List Algorithms & Prime Generator (Java)

This project demonstrates multiple linked list algorithms implemented in Java, including list reversal, cyclic rotation, and a prime number generator using linked list manipulation.

Originally completed as part of a Data Structures course (CS2050), this project focuses on pointer manipulation, algorithm implementation, and list traversal logic.

---

## 📚 Concepts Demonstrated

- Singly Linked List manipulation
- Reverse Linked List algorithm
- Linked List cyclic rotation
- Prime number generation using list filtering
- Node pointer updates and reference management
- Iterative traversal logic
- Basic algorithmic complexity awareness

---

## 🔁 Reverse Linked List

Implements the classic in-place reversal algorithm.

**Goal:** Reverse the links between nodes so the last node becomes the head.

### Core Idea:
- Track previous, current, and next nodes
- Redirect each node’s `next` pointer
- Update head reference at completion

Time Complexity: **O(n)**  
Space Complexity: **O(1)**

---

## 🔄 Linked List Cycle (Rotation)

Moves the first node of the list to the back.

**Goal:** Rotate the list forward by one position.

### Core Idea:
- Track the second node
- Find the last node
- Reconnect pointers
- Update head reference

Time Complexity: **O(n)**  
Space Complexity: **O(1)**

---

## 🔢 Prime Number Generator

Implements a filtering-based approach to generate prime numbers using linked list manipulation.

### Process:
- Populate list with candidate integers
- Iteratively remove composite numbers
- Store discovered primes
- Display results

Demonstrates:
- Iterative filtering
- Modulo divisibility checks
- Dynamic list modification

---

## 🛠 How to Run

Compile:

```bash
javac *.java
```

Run:

```bash
java Primes
```

(or run the appropriate driver class included in the project)

---

## 🎯 Why This Project Matters

This project strengthens understanding of:

- Pointer manipulation
- In-place algorithm design
- Linked structure traversal
- Reference reassignment logic
- Building algorithms without built-in collection utilities

These are foundational concepts for technical interviews and backend systems programming.

---

## 👨‍💻 Author

Cameron Pruett  
Computer Science Student  
Data Structures & Algorithms Focus

