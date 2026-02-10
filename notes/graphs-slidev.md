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

> Pairwise connections between entities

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

## Related Linked Structures

::left::

**Linked-list**

- A **directed**, **connected**, **acyclic** graph with each node having at most one outgoing edge and at most one incoming edge
  - connected: path between every pair of nodes
  - acyclic: no cycles

```mermaid
graph LR
    6 --> 4 --> 1 --> 8
```

::right::

**Tree**

- An **undirected**, **connected**, **acyclic** graph

```mermaid
graph 
    6 --- 4
    6 --- 1
    6 --- 8
    8 --- 3
```
---
layout: two-cols-header
---

## Implementation: Adjacency Set

::left::

- **Map** from vertex to **set** of adjacent vertices

    ```java
    Map<V, Set<V>> adjacencySet = new HashMap<>();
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

Why does a graph state look different from the state of linked-lists or BSTs?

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

- This is analogous to using a Set as a Map i.e. the set is keyed on part of the item type with the rest of the item type being the value associated with the key.
- So simpler to just use a Map with 'V' types from the start
- The critical factor is that there is **no starting vertex in a graph**

---
layout: two-cols-header
---

## Implementation: Adjacency Matrix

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