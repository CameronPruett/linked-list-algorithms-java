# Linked List Algorithms & Prime Generator (Java)

A Java implementation of core linked list algorithms and a prime number generator built from scratch using pointer-based data structures.

This project demonstrates in-place linked list manipulation, algorithmic pointer control, and dynamic list filtering without using Java’s built-in collection utilities.

---

## 📚 Concepts Demonstrated

- Singly Linked List implementation
- In-place reverse linked list algorithm
- Linked list rotation (cycle operation)
- Prime number generation via iterative filtering
- Node pointer updates and reference management
- Iterative traversal logic
- Time and space complexity analysis

---

## 🔁 Reverse Linked List

Implements the classic in-place reversal algorithm.

**Goal:** Reverse the links between nodes so the last node becomes the head.

### Core Idea:
- Track `previous`, `current`, and `next` node references
- Redirect each node’s `next` pointer
- Update head reference after traversal completes

**Time Complexity:** O(n)  
**Space Complexity:** O(1)

---

## 🔄 Linked List Rotation (Cycle)

Moves the first node of the list to the back.

**Goal:** Rotate the list forward by one position.

### Core Idea:
- Store reference to the second node
- Traverse to locate the last node
- Reconnect pointers to reposition the first node
- Update head reference

**Time Complexity:** O(n)  
**Space Complexity:** O(1)

---

## 🔢 Prime Number Generator

Implements a filtering-based approach to generate prime numbers using linked list manipulation (similar in spirit to the Sieve of Eratosthenes).

### Process:
- Populate a list with candidate integers
- Iteratively remove composite numbers
- Store discovered primes
- Display results

Demonstrates:
- Iterative filtering
- Modulo-based divisibility checks
- Dynamic node removal
- List restructuring during traversal

---

## 🗂 Project Structure

src/
LList.java
ListInterface.java
LinkedListExtensionsTest.java
Primes.java

---

## 🛠 How to Run

Compile:

bash
javac *.java

Run:
java Primes

🎯 Why This Project Matters

This project strengthens understanding of:

- Pointer manipulation

- In-place algorithm design

- Linked structure traversal

- Reference reassignment logic

- Implementing algorithms without built-in collection frameworks

👨‍💻 Author

Cameron Pruett
Computer Science Student
Focused on Data Structures, Algorithms, and Systems Development
