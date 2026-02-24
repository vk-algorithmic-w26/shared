---
theme: neversink
neversink_slug: 'Vishesh Khemani'
addons:
  - slidev-component-poll
pollSettings:
  anonymous: true
drawings:
  presenterOnly: true
  syncAll: false
---

#  Graphs

---

## Recap

```mermaid
graph
  subgraph Lists
    DynamicArray
    CircularArray
    SinglyLinkedList
    DoublyLinkedList
  end

  subgraph Queues
    LIFO
    FIFO
    PQ
  end

  subgraph SetsOrMaps[Sets/Maps]
    HashSet
    TreeSet
  end

  Node
  SinglyLinkedList --> Node
  DoublyLinkedList --> Node
  LIFO --> DynamicArray
  LIFO --> SinglyLinkedList
  FIFO --> CircularArray
  FIFO --> DoublyLinkedList
  PQ --> DynamicArray
  HashSet --> DynamicArray
  HashSet --> SinglyLinkedList
  TreeSet --> Node
```

---

## Today: Graphs

```mermaid
graph
  subgraph Lists
    DynamicArray
    CircularArray
    SinglyLinkedList
    DoublyLinkedList
  end

  subgraph Queues
    LIFO
    FIFO
    PQ
  end

  subgraph SetsOrMaps[Sets/Maps]
    HashSet
    TreeSet
  end

  Graphs
  style Graphs stroke-width:4px

  Node
  SinglyLinkedList --> Node
  DoublyLinkedList --> Node
  LIFO --> DynamicArray
  LIFO --> SinglyLinkedList
  FIFO --> CircularArray
  FIFO --> DoublyLinkedList
  PQ --> DynamicArray
  HashSet --> DynamicArray
  HashSet --> SinglyLinkedList
  TreeSet --> Node
  Graphs --> SetsOrMaps
```

---

## Structure

<img src="/images/graph.excalidraw.svg" width="70%" />

---
layout: two-cols-header
---

## Drawing Tool: Mermaid

::left::

```
graph
    A --- C
    A --- B
    A --- D
    B --- D
```

```mermaid
graph
    A --- C
    A --- B
    A --- D
    B --- D
```

::right::

```
graph 
    A --> C
    A --> B
    A --> D
    B --> D
```

```mermaid
graph 
    A --> C
    A --> B
    A --> D
    B --> D
```

---

## Semantics

> Pairwise connections/relationships between entities

| **Graph** | **Vertices** | **Edges** |
| --- | --- | --- |
| Web | web page | link |
| Transportation | intersection | road |
| Social | person | relationship |
| Nervous System | neuron | synapse |
| Chemical | atom | bond |
| Software | module | call |
| ... | ... | ... |

---
layout: two-cols-header
---

## Related Structures: Linked Lists

::left::

```mermaid
graph LR
    6 --> 4 --> 1 --> 8
```

<Poll 
  question="How is a linked-list like a graph?"
  :answers="['It\'s not', 'It\'s similar, but not quite a graph', 'It\'s a graph with some constraints', 'Every graph is a linked list']"
  :correct="0"
  displayResults="poll" clearable=True />

::right::

<v-clicks>

- A **directed**, **connected**, **acyclic** graph the following constraints:
  - each node has at most one outgoing edge
  - each node has at most one incoming edge
- *Connected*: path between every pair of nodes
- *Acyclic*: no cycles

</v-clicks>



---
layout: two-cols-header
---

## Related Structures: Trees

::left::

```mermaid
graph
    6 --- 4
    6 --- 1
    6 --- 8
    8 --- 3
```

::right::

<Poll 
  question="How is a linked-list like a graph?"
  :answers="['It\'s not', 'It\'s similar, but not quite a graph', 'It\'s a graph with some constraints', 'Every graph is a tree']"
  :correct="0"
  displayResults="poll" clearable=True />


<v-clicks>

- An **undirected**, **connected**, **acyclic** graph (every one of them)
- Can "hold" any node as the root, and let the rest of the tree hang from it

</v-clicks>



---
layout: two-cols-header
---

## Implementation 1: Adjacency Set

::left::

- **Map** from vertex to **set** of adjacent vertices

    ```java
    Map<V, Set<V>> adjacencySet;
    ```

  - Map impl? HashMap (or TreeMap if vertex ordering is significant)
  - Set impl? HashSet (or TreeSet if vertex ordering is significant)    

- Space complexity: O(|V| + |E|) 

::right::

```mermaid
graph 
    A --> C
    A --> B
    A --> D
    B --> D
```

```
A -> {B, C, D}
B -> {D}
C -> {}
D -> {}
```

---

## Aside

Why does a graph representation look different from the representation of related structures like linked-lists and trees (which use nodes)?

- Alternative:

    ```java
    class Node<V> {
        V name;
        Set<Node<V>> neighbors;
    }
    ```

- No starting vertex, so need a set of all vertices.

    ```java
    Set<Node<V>> vertices;
    ```

- This is equivalent to using a Set as a Map i.e. the set is keyed on part of the item type with the rest of the item type being the value associated with the key.
- So simpler to just use a Map with 'V' types from the start
- The critical factor is that there is **no starting vertex in a graph**

---
layout: two-cols-header
---

## Implementation 2: Adjacency Matrix

::left::

- Associate vertices with integers from 0 to |V| - 1
- |V| by |V| matrix
- `matrix[i][j] = 1` if the edge $V_i \rightarrow V_j$ exists (otherwise it's 0)  

- Space complexity: $O(|V|^2)$ 
  - OK for dense graphs but not for sparse graphs
  - Most real-world graphs are sparse

::right::

```mermaid
graph LR
    A --> C
    A --> B
    A --> D
    B --> D
```

| | A | B | C | D |
| --- | --- | --- | --- | --- |
| A | 0 | 1 | 1 | 1 |
| B | 0 | 0 | 0 | 1 |
| C | 0 | 0 | 0 | 0 |
| D | 0 | 0 | 0 | 0 |

---
layout: two-cols-header
---

## Graph Traversal: BFS

::left::

- **Breadth First Search**
- Explore all neighbors first
- Then explore all the unexplored neighbors of each neighbor
- And so on
- The search fans out breadth-wise
- Need a `visiting` and a `visited` set
  - Though can get way with just one of them in BFS

::right::

```java
void BFS(Vertex src, Consumer<Vertex> visitor) {
  Set<Vertex> visiting = new HashSet<>();
  Set<Vertex> visited = new HashSet<>();
  Queue<Vertex> queue = new Queue<>();
  queue.enqueue(src);
  visiting.add(src);

  while (!queue.isEmpty()) {
    Vertex v = queue.dequeue();
    visitor.accept(v);
    visiting.remove(v); visited.add(v);
    for (Vertex w : v.getNeighbors()) {
      if (!visiting.contains(w) && !visited.contains(w)) {
        queue.enqueue(w);
        visiting.add(w);
      }
    }
  }
}
```

---
layout: two-cols-header
---

## Graph Traversal: BFS Trace 1

::left::

```mermaid
graph
  style B stroke-width:4px
  A --- C
  A --- B
  A --- D
  B --- D
```

::right::

`BFS(B, visitor)`

| Step | queue | visiting | visited |
| --- | --- | --- | --- |
| Initial | [B] | {B} | {} |
| Iteration 1 dequeue | [] | {} | {B} |
| Iteration 1 neighbors | [A, D] | {A, D} | {B} |


---
layout: two-cols-header
---

## Graph Traversal: BFS Trace 2

::left::

```mermaid
graph
  style B stroke-width:4px
  style A stroke-width:4px
  A --- C
  A --- B
  A --- D
  B --- D
```

::right::

`BFS(B, visitor)`

| Step | queue | visiting | visited |
| --- | --- | --- | --- |
| Initial | [B] | {B} | {} |
| Iteration 1 dequeue | [] | {} | {B} |
| Iteration 1 neighbors | [A, D] | {A, D} | {B} |
| Iteration 2 dequeue | [D] | {D} | {B, A} |
| Iteration 2 neighbors | [D, C] | {D, C} | {B, A} |

---
layout: two-cols-header
---

## Graph Traversal: BFS Trace 3

::left::

```mermaid
graph
  style B stroke-width:4px
  style A stroke-width:4px
  style D stroke-width:4px
  A --- C
  A --- B
  A --- D
  B --- D
```

::right::

`BFS(B, visitor)`

| Step | queue | visiting | visited |
| --- | --- | --- | --- |
| ... | ... | ... | ... |
| Iteration 2 dequeue | [D] | {D} | {B, A} |
| Iteration 2 neighbors | [D, C] | {D, C} | {B, A} |
| Iteration 3 dequeue | [C] | {C} | {B, A, D} |
| Iteration 3 neighbors | [C] | {C} | {B, A, D} |

---
layout: two-cols-header
---

## Graph Traversal: BFS Trace 4

::left::

```mermaid
graph
  style B stroke-width:4px
  style A stroke-width:4px
  style D stroke-width:4px
  style C stroke-width:4px
  A --- C
  A --- B
  A --- D
  B --- D
```

::right::

`BFS(B, visitor)`

| Step | queue | visiting | visited |
| --- | --- | --- | --- |
| ... | ... | ... | ... |
| Iteration 3 dequeue | [C] | {C} | {B, A, D} |
| Iteration 3 neighbors | [C] | {C} | {B, A, D} |
| Iteration 4 dequeue | [] | {} | {B, A, D, C} |
| Iteration 4 neighbors | [] | {} | {B, A, D, C} |
| Done | | | |

---

## BFS Uses

- Shortest path between two nodes in an unweighted graph
- Finding connected nodes

---
layout: two-cols-header
---

## Graph Traversal: DFS

::left::

- **Depth First Search**
- Explore first neighbor, then its first neighbor and so on
- The search progresses depth-wise
- Need a `visiting` and a `visited` set

::right::

```java
void DFS(Vertex src, Consumer<Vertex> visitor) {
  Set<Vertex> visiting = new HashSet<>();
  Set<Vertex> visited = new HashSet<>();
  Stack<Vertex> stack = new Stack<>();
  stack.push(src);
  visiting.add(src);

  while (!stack.isEmpty()) {
    Vertex v = stack.pop();
    visitor.accept(v);
    visiting.remove(v); visited.add(v);
    for (Vertex w : v.getNeighbors()) {
      if (!visiting.contains(w) && !visited.contains(w)) {
        stack.push(w);
        visiting.add(w);
      }
    }
  }
}
```

---
layout: two-cols-header
---

## Graph Traversal: DFS Trace 1

::left::

```mermaid
graph
  style B stroke-width:4px
  A --- C
  A --- B
  A --- D
  B --- D
```

::right::

`DFS(B, visitor)`

| Step | stack | visiting | visited |
| --- | --- | --- | --- |
| Initial | [B] | {B} | {} |
| Iteration 1 pop | [] | {} | {B} |
| Iteration 1 neighbors | [D, A] | {D, A} | {B} |


---
layout: two-cols-header
---

## Graph Traversal: DFS Trace 2

::left::

```mermaid
graph
  style B stroke-width:4px
  style A stroke-width:4px
  A --- C
  A --- B
  A --- D
  B --- D
```

::right::

`DFS(B, visitor)`

| Step | queue | visiting | visited |
| --- | --- | --- | --- |
| Initial | [B] | {B} | {} |
| Iteration 1 pop | [] | {} | {B} |
| Iteration 1 neighbors | [D, A] | {D, A} | {B} |
| Iteration 2 pop | [D] | {D} | {B, A} |
| Iteration 2 neighbors | [D, C] | {D, C} | {B, A} |

---
layout: two-cols-header
---

## Graph Traversal: DFS Trace 3

::left::

```mermaid
graph
  style B stroke-width:4px
  style A stroke-width:4px
  style C stroke-width:4px
  A --- C
  A --- B
  A --- D
  B --- D
```

::right::

`DFS(B, visitor)`

| Step | queue | visiting | visited |
| --- | --- | --- | --- |
| ... | ... | ... | ... |
| Iteration 2 pop | [D] | {D} | {B, A} |
| Iteration 2 neighbors | [D, C] | {D, C} | {B, A} |
| Iteration 3 pop | [D] | {D} | {B, A, C} |
| Iteration 3 neighbors | [D] | {D} | {B, A, C} |

---
layout: two-cols-header
---

## Graph Traversal: DFS Trace 4

::left::

```mermaid
graph
  style B stroke-width:4px
  style A stroke-width:4px
  style C stroke-width:4px
  style D stroke-width:4px
  A --- C
  A --- B
  A --- D
  B --- D
```

::right::

`DFS(B, visitor)`

| Step | queue | visiting | visited |
| --- | --- | --- | --- |
| ... | ... | ... | ... |
| Iteration 3 pop | [D] | {D} | {B, A, C} |
| Iteration 3 neighbors | [D] | {D} | {B, A, C} |
| Iteration 4 pop | [] | {} | {B, A, C, D} |
| Iteration 4 neighbors | [] | {} | {B, A, C, D} |
| Done | | | |

---

## DFS Uses

- Cycle detection
- Finding connected nodes

---
layout: two-cols-header
---

## Common Graph Algorithms

::left::

- Traversal
  - BFS
  - DFS
- Shortest Path
  - Dijkstra: weighted graphs with non-negative weights
  - Bellman-Ford: handles negative weights
- Connectivity
  - Union-Find (Disjoint Set)

::right::

- Trees & Spanning
  - Kruskal: minimum spanning tree using Union-Find
- Ordering
  - Topological Sort: linear ordering of nodes in a DAG (directed acyclic graph)

---
layout: two-cols-header
---

## Common Graph Interview Questions

| **Problem Type** | **Underlying Algorithm** |
| --- | --- |
| "Can you reach city B from city A?" | BFS or DFS |
| "Find shortest path between two nodes" | BFS (unweighted) or Dijkstra |
| "Detect a cycle in dependencies" | DFS with visited/in-progress state |
| "Task scheduling with prerequisites" | Topological sort |
| "Minimum cost to connect all nodes" | Kruskal's |
| "Find all paths between two nodes" | DFS with backtracking | 
| "Clone a graph" | BFS with HashMap from node to clone-node |
| "Word ladder / transformation" | BFS on implicit graph |
