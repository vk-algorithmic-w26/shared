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

## Interface

```java
interface Graph<V> {
    void addVertex(V vertex);
    void addEdge(V v1, V v2);
    Iterable<V> getVertices();
    Iterable<V> getNeighbors(V vertex);
    boolean hasVertex(V vertex);
    boolean hasEdge(V v1, V v2);
}
```