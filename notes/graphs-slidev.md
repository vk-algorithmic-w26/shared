---
theme: neversink
neversink_slug: 'Vishesh Khemani'
addons:
  - slidev-component-poll
pollSettings:
  anonymous: true
drawings:
  presenterOnly: true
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

## Path Finding

::left::

- We know:
  - What a graph is
  - How it models many systems in the world, both natural and engineered
  - How it can be defined as a data type
- Now how do we make use of the Graph data type to solve useful problems?
- Most common uses involve finding a path between vertices

::right::

- Examples:
  - Transportation
    - What is the shortest route from intersection A to intersection B?
  - Internet
    - Which routers form an optimal path from the source to the destination
  - Social
    - Degrees of separation: most people are six or fewer social connections away from each other (aka the Kevin Bacon number for actors)
  - Others?

---
layout: two-cols-header
---

## Path Finding Algorithm

::left::

```mermaid
graph
  A --- B
  A --- C
  A --- D
  B --- D
```

- Undirected graph
- Find shortest path from a source node (e.g. B) to a destination node (e.g. C)

::right::

Strategy: Breadth First Search (BFS) with distance tracking

<Transform :scale=0.7>

- Initialize a map of shortest distances, **destToDist**, to `{B:0}`
- Enqueue `B` in a FIFO **queue** 
- While the queue is not empty:
  - Dequeue the next node: `v`
  - Set distance `d = 1 + destToDist[v]`
  - For each node `w` that's a neighbor of `v`:
    - If `w` is not in `destToDist`:
      - Put `{w: d}` into `destToDist`
      - Enqueue `w`
- return `destToDist[C]` or error if it's not in the map

</Transform>

---
layout: two-cols-header
---

## Path Finding Trace

::left::

```mermaid
graph
  A --- B
  A --- C
  A --- D
  B --- D
```

- Undirected graph
- Find shortest path from a source node (e.g. B) to a destination node (e.g. C)

::right::

<Transform :scale=0.8>

<v-clicks>

| Step | destToDist | queue | 
| --- | --- | --- |
| Initialize | {B:0} | [B] |
| Dequeue B | {B:0} | [] |
| Process neighbors | {B:0, A:1, D:1} | [A, D] |
| Dequeue A | {B:0, A:1, D:1} | [D] |
| Process neighbors | {B:0, A:1, D:1, C:2} | [D, C] |
| Dequeue D | {B:0, A:1, D:1, C:2} | [C] |
| Process neighbors | {B:0, A:1, D:1, C:2} | [C] |
| Dequeue C | {B:0, A:1, D:1, C:2} | [] |
| Process neighbors | {B:0, A:1, D:1, C:2} | [] |

</v-clicks>

</Transform>

