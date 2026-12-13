# Algorithms and Data Structures in Java

My solutions to the programming exercises from the course **Grundlagen: Algorithmen und Datenstrukturen (GAD)** at the Technical University of Munich, summer semester 2025. The projects are sorted by topic, and each one is a small, standalone Gradle project.

**Java 17 · Gradle · no external dependencies**

## Projects

### 1. Basics

| Project | What it does |
|---|---|
| [Maze Solver](01-basics/maze-solver) | Finds the way through a maze by always keeping one hand on the wall, and shows the path in a Swing window |
| [Binary Search](01-basics/binary-search) | Finds values, lower and upper bounds, and value ranges in a sorted array |
| [Dynamic Array](01-basics/dynamic-array) | A resizing array, with a stack, a ring-buffer queue and a two-stack queue built on top of it |

### 2. Hashing

| Project | What it does |
|---|---|
| [Hashing with Chaining](02-hashing/hashing-with-chaining) | Generic hash table that stores collisions in lists and allows several values per key |
| [Double Hashing](02-hashing/double-hashing) | Open-addressing hash table with two hash functions, for `Integer` and `String` keys |

### 3. Sorting

| Project | What it does |
|---|---|
| [Comparison Sorts](03-sorting/comparison-sorts) | Selection sort, merge sort and quicksort with several pivot strategies, plus a benchmark against Java's own sort |
| [Radix Sort](03-sorting/radix-sort) | Decimal radix sort, and a binary version that also handles negative numbers |

### 4. Heaps

| Project | What it does |
|---|---|
| [N-ary Heap](04-heaps/n-ary-heap) | Max-heap with a configurable number of children per node, and heapsort |
| [Binomial Heap](04-heaps/binomial-heap) | Min-heap made of binomial trees, with `insert`, `min` and `deleteMin` |

### 5. Trees

| Project | What it does |
|---|---|
| [AVL Tree](05-trees/avl-tree) | Self-balancing binary search tree with insert, find and validation |
| [(a,b)-Tree](05-trees/ab-tree) | Balanced multiway search tree with insert, find, remove and validation |

### 6. Graphs

| Project | What it does |
|---|---|
| [Graph Algorithms](06-graphs/graph-algorithms) | Weighted graph with breadth-first search, connected components and Dijkstra's shortest paths |

The heaps and trees can also print themselves in [Graphviz](https://graphviz.org/) DOT format, which is handy for seeing what they look like.

## Running a project

You need JDK 17. Build a project from its own folder, then start one of its demo classes:

```bash
cd 05-trees/avl-tree
./gradlew classes
java -cp build/classes/java/main gad.avl.AVLTree
```

| Project | Demo classes |
|---|---|
| Maze Solver | `gad.maze.Walker` |
| Binary Search | `gad.binarysearch.BinSea` |
| Dynamic Array | `gad.dynamicarray.DynamicStack`, `gad.dynamicarray.RingQueue`, `gad.dynamicarray.StackyQueue` |
| Double Hashing | `gad.doublehashing.Main` |
| Comparison Sorts | `gad.simplesort.SortingComparison` |
| Radix Sort | `gad.radix.BinaryRadixSort` |
| N-ary Heap | `gad.sortingHeaps.NaryHeap` |
| Binomial Heap | `gad.binomilia.BinomialHeap` |
| AVL Tree | `gad.avl.AVLTree` |
| (a,b)-Tree | `gad.abtree.ABTree` |

Hashing with Chaining and Graph Algorithms have no demo.

## Known limitations

- `DualPivotQuicksort` is unfinished: it chooses its pivots but doesn't partition the array yet, so larger arrays stay unsorted.
- `RingQueue` can throw an exception when elements are removed after the buffer has wrapped around.

## Credits

The exercise templates, including the interfaces and some helper classes, were provided by the GAD course team at TUM.
