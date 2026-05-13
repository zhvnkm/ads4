# Assignment 4: Graph Traversal and Representation System

## Project Overview
This project implements a graph data structure using an **Adjacency List** and provides algorithms for graph traversal: **Breadth-First Search (BFS)** and **Depth-First Search (DFS)**. The goal is to analyze the performance of these algorithms on different graph sizes.

## Class Descriptions
*   **Vertex**: Represents a node in the graph with a unique identifier `id`.
*   **Edge**: Represents a connection between a `source` and a `destination` vertex.
*   **Graph**: Manages the graph structure using an **Adjacency List** and includes methods like `addVertex` and `addEdge`.
*   **Traversal**: Contains the logic for the required algorithms: **BFS** and **DFS**.
*   **Experiment**: Handles execution and performance analysis of the algorithms.

## Algorithm Descriptions
### Breadth-First Search (BFS)
*   **Logic**: Explores the graph layer by layer, visiting all neighbors at the current depth before moving deeper.
*   **Use Case**: Finding the shortest path in unweighted graphs.
*   **Time Complexity**: $O(V + E)$, where $V$ is vertices and $E$ is edges.

### Depth-First Search (DFS)
*   **Logic**: Explores as far as possible along each branch before backtracking.
*   **Use Case**: Topological sorting and detecting cycles.
*   **Time Complexity**: $O(V + E)$.

## Experimental Results
Execution time was measured using `System.nanoTime()` for different graph sizes:

| Graph Size (Vertices) | BFS Time (ns) | DFS Time (ns) |
| :--- | :--- | :--- |
| **Small (10)** | 1833994 | 627022 |
| **Medium (30)** | 1201741 | 1350983 |
| **Large (100)** | 42526921 | 14691305 |

> **Note**: These values are based on the output of the `Main.java` execution.

## Screenshots
Below is the output of the program showing the traversal orders and execution times:

![Program Output](output.png)

## Reflection
*   **Learning**: Gained experience in implementing graph structures and understanding traversal logic.
*   **Challenges**: Managing recursion in DFS and ensuring efficient adjacency list representation.