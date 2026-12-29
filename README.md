# Java Data Structures & Algorithms (From Scratch)

A comprehensive library of foundational data structures and classical algorithms implemented **from scratch** in pure Java—built without relying on standard `java.util` collection implementations (`ArrayList`, `LinkedList`, `Stack`, `Queue`, `HashMap`, `PriorityQueue`). Each module combines asymptotic complexity analysis with practical applications in **Network Routing, Information Theory, and Security Systems**.

---

## Composition Architecture

Rather than treating data structures in isolation, higher-level structures and algorithms in this repository are composed directly on top of the custom primitives built in earlier phases:

```text
+-------------------------------------------------------------------+
|                        MyGraph<T> (Phase 4)                       |
|        Weighted Adjacency List, BFS, DFS & Dijkstra Routing       |
+---+---------------+---------------+---------------+---------------+
    |               |               |               |
    v               v               v               v
MyHashTable<K,V>  MyMinHeap<T>    MyQueue<T>      MyStack<T>
(Chaining+Rehash) (Array-Backed)   (FIFO)          (LIFO)
                    |               |               |
                    |               v               |
                    |       MyDoublyLinkedList<T>   |
                    |       (O(1) Head/Tail Ops)    |
                    v                               v
             HuffmanCoding                   MyArrayList<T>
             (Prefix-Free)                (2x / 0.25x Resizing)

Standalone Modules:
  • MyBinarySearchTree<T>  (Recursive BST, 3-Case Deletion, Height & In-Order)
  • BloomFilter<T>         (Probabilistic BitSet, FNV-1a + Murmur3 Double Hashing)
```

---

## Asymptotic Complexity Summary

| Category | Class | Core Operations | Time Complexity (Avg / Worst) | Space Complexity |
| :--- | :--- | :--- | :--- | :--- |
| **Linear** | `MyArrayList<T>` | `get`, `set` / `add` / `remove` | $O(1)$ / $O(1)$ amortized / $O(n)$ | $O(n)$ |
| **Linear** | `MyDoublyLinkedList<T>` | `addFirst`, `addLast`, `removeFirst`, `removeLast` / `get` | $O(1)$ / $O(n)$ | $O(n)$ |
| **Linear (ADT)** | `MyStack<T>` | `push`, `pop`, `peek` | $O(1)$ amortized (`push`), $O(1)$ (`pop`) | $O(n)$ |
| **Linear (ADT)** | `MyQueue<T>` | `enqueue`, `dequeue`, `top` | $O(1)$ | $O(n)$ |
| **Trees** | `MyBinarySearchTree<T>` | `insert`, `contains`, `remove` / `inOrderTraversal` | $O(\log n)$ avg, $O(n)$ worst / $O(n)$ | $O(n)$ |
| **Priority Queue** | `MyMinHeap<T>` | `peek` / `insert`, `extractMin` | $O(1)$ / $O(\log n)$ | $O(n)$ |
| **Compression** | `HuffmanCoding` | `build` / `encode`, `decode` | $O(n + k \log k)$ / $O(\text{bits})$ | $O(k)$ |
| **Hashing** | `MyHashTable<K, V>` | `put`, `get`, `remove` (Separate Chaining) | $O(1)$ avg, $O(n)$ worst | $O(n + m)$ |
| **Probabilistic** | `BloomFilter<T>` | `add`, `mightContain` (Double Hashing) | $O(k)$ | $O(m)$ bits |
| **Graphs** | `MyGraph<T>` | `bfs`, `dfs` / `dijkstra` | $O(V + E)$ / $O((V + E) \log V)$ | $O(V + E)$ |

---

## Theoretical & Engineering Highlights

### 1. Linear Structures & Amortized Analysis
* **`MyArrayList<T>`**: Uses geometric $2\times$ expansion when full and $\frac{1}{4}$-threshold shrinking upon deletion to maintain $O(1)$ amortized `add` cost while preventing boundary thrashing.
* **`MyDoublyLinkedList<T>`**: Maintains bidirectional `head` and `tail` pointers for $O(1)$ insertion/deletion at both ends, optimizing `get(index)` by traversing from the closer endpoint ($\le \frac{n}{2}$ steps).
* **`MyStack<T>` & `MyQueue<T>`**: Implemented via composition over `MyArrayList` and `MyDoublyLinkedList`, supporting balanced logical expression validation and FIFO network packet buffering.

### 2. Trees, Heaps & Information Theory
* **`MyBinarySearchTree<T>`**: Supports generic `Comparable` keys, recursive height calculation, sorted `inOrderTraversal`, and full 3-case node removal using the in-order successor.
* **`MyMinHeap<T>` & `HuffmanCoding`**: Maps a complete binary tree onto `MyArrayList` using index arithmetic ($2i+1$, $2i+2$, $\lfloor(i-1)/2\rfloor$) to drive **Huffman's greedy prefix-free compression**, including single-character edge-case handling.

### 3. Hashing & Probabilistic Membership
* **`MyHashTable<K, V>`**: Resolves collisions via separate chaining with bit-spread hashing (`hash ^ (hash >>> 16)`) and automatic $2\times$ rehashing when the load factor exceeds $\lambda = 0.75$.
* **`BloomFilter<T>`**: Sizes its bit array and hash count from expected capacity $n$ and target false-positive rate $p$:
  $$m = -\frac{n \ln p}{(\ln 2)^2}, \qquad k = \frac{m}{n} \ln 2$$
  Uses double hashing ($g_i(x) = (h_1(x) + i \cdot h_2(x)) \bmod m$) combining **FNV-1a** and **Murmur3-mix** for fast, low-memory malicious IP filtering.

### 4. Weighted Graphs & Shortest-Path Routing
* **`MyGraph<T>`**: Represents directed or undirected weighted topologies in $\Theta(V + E)$ space using `MyHashTable<T, MyArrayList<Edge<T>>>`, implementing iterative **BFS**, **DFS**, and **Dijkstra's minimum-latency routing algorithm** via `MyMinHeap` and path reconstruction via `MyStack`.

---

## Project Structure

```text
Java-data-structures/
├── MyArrayList.java          # Generic dynamic array with amortized O(1) resizing
├── MyDoublyLinkedList.java   # Generic doubly linked list with O(1) head/tail ops
├── MyStack.java              # LIFO stack backed by MyArrayList
├── MyQueue.java              # FIFO queue backed by MyDoublyLinkedList
├── MyBinarySearchTree.java   # Generic BST with recursive traversals & deletion
├── MyMinHeap.java            # Array-backed binary min-heap
├── HuffmanCoding.java        # Greedy lossless text compression using MyMinHeap
├── MyHashTable.java          # Separate-chaining hash table with dynamic rehashing
├── BloomFilter.java          # Probabilistic set membership filter (FNV-1a + Murmur3)
├── MyGraph.java              # Weighted graph with BFS, DFS, and Dijkstra routing
├── Main.java                 # Driver program demonstrating network routing & traversals
└── README.md                 # Project documentation and complexity analysis
```

---

## Build & Run

```bash
javac *.java
java Main
```