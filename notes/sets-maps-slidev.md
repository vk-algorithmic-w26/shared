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

#  Sets/Maps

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

  Node
  SinglyLinkedList --> Node
  DoublyLinkedList --> Node
  LIFO --> DynamicArray
  LIFO --> SinglyLinkedList
  FIFO --> CircularArray
  FIFO --> DoublyLinkedList
  PQ --> DynamicArray
```

---
layout: two-cols-header
---

## The Search Problem

::left::

<v-clicks>

### Set

> A collection of unique items

Example: `{1, 5, 6, 2}`

Use cases:
- Set of students in a class
- Set of machines in a lab
- ...

Core operations:
- `boolean add(key)`: returns whether added
- `boolean contains(key)`
- `boolean remove(key)`: returns whether removed

</v-clicks>

::right::

<v-clicks>

### Map

> A collection of unique keys with associated values

Example: `{"zara": 1234, "susan": 5678}` is a map from name to id

Use cases:
- Dictionary <small>(phone book, english dictionary, DB primary key, ...)</small>
- Index <small>(web search, book index, DB secondary key, ...)</small>

Core operations:
- `Value put(key, value)`: returns previous value
- `Value get(key)`
- `Value remove(key)`: returns value removed

</v-clicks>

---

## Sets vs Maps


<v-clicks>

- A `Set` of keys can be implemented as a `Map` that maps each key to a bogus value (void, boolean, whatever)
- So implementations essentially the same
- Only the interfaces are different

</v-clicks>

---

## What Doesn't Work

<v-clicks>

Unsorted lists (array-based or linked)
- Why not? Search is $O(n)$ which makes all ops $O(n)$

Sorted lists (array-based)
- Why not? Although search is $O(\lg n)$, put/remove require $O(n)$ shifting

General Queues (FIFO, LIFO, Priority)
- Why not? Search is $O(n)$ which makes all ops $O(n)$
  
</v-clicks>

---

## What Works?

<v-clicks>

- If keys are unordered (or the ordering is insignificant)
  - **Hashing** based solutions: `HashSet/HashMap`
- If keys are ordered (and the ordering is significant)
  - **Balanced-search-tree** based solutions: `TreeSet/TreeMap`

</v-clicks>

---
layout: section
---

# Hashing

---
layout: two-cols-header
---

## HashSet/HashMap

::left::

<v-clicks>

- Divide keys into $m$ small groups
  - Trade off: larger $m$ => smaller groups but more memory
  - If $N = c \times m$ then avg. group size is $c$
    - Want $c < 10$
- In each group store the keys in an unordered list (e.g. linked-list) and use sequential search 
    - $O(c) \rightarrow O(1)$
- How to divide the keys into the $m$ groups?
  - Use a **hash function** that maps each key into a hash value between 0 and $m-1$
    - e.g. ```Math.abs(key.hashCode() % m)```

</v-clicks>

::right::

Array of $m$ lists of key-value entries

<img src="/images/hash.excalidraw.svg" />

---
layout: image-right
image: /images/hash.excalidraw.svg
backgroundSize: contains
---

## Performance

| | HashSet/HashMap |
| --- | --- |
| `put` | $O(1)$ avg, $O(n)$ worst |
| `get` | $O(1)$ avg, $O(n)$ worst |
| `remove` | $O(1)$ avg, $O(n)$ worst |

- May need to dynamically adjust $m$ based on number of keys
  - Want $\frac{N}{m} < 10 \implies m > \frac{N}{10}$

---
layout: two-cols-header
---

## Hash Function

::left::

<v-clicks>

Requirements:
1. Deterministic: same key always produces same hash code
2. Equality: equal keys *must* have the same hash code
3. Collisions: unequal objects *may* have the same hash code
   1. But hash codes should be evenly distributed 
4. Speed: should be fast to compute hash code
   
</v-clicks>

::right::

<v-clicks>

Guidance:
- In Java use `Objects.hash("John", 25, true);`
- Use as much of the key as feasible
- Choose $m$ to be prime when using $x \% m$
  - If $m$ is composite (e.g. 6) and $f$ is a factor of $m$ (e.g. 3), then all keys that are multiples of $f$ (e.g. 3, 6, 9, 12, ...) will hash to a small set of buckets (e.g. indices 0 and 3)

</v-clicks>

---

## Common Questions

<v-clicks>

- Two sum: find two numbers in a list that add up to target
- Contains duplicate: check if a list has duplicates
- Anagrams: check if two strings are anagrams
  - frequency counting
- ...

</v-clicks>

---
layout: two-cols-header
---

## Advanced: Consistent Hashing

::left::

<v-clicks>

Problem: 
- Keys e.g. users 
- Buckets e.g. servers
- Hash each key to one bucket, such that
  - If a bucket is added or removed, only a small subset of keys get rehashed

</v-clicks>

::right::

<v-clicks>

Solution:

- Hash keys (as usual)
- But also hash buckets!
- Choose bucket *closest to the key in hash space*
- Leads to $1/\text{num-buckets}$ of the keys rehashing 

<img src="/images/consistent-hashing.excalidraw.svg" />

</v-clicks>

---
layout: section
---

# Balanced Search Trees

---
layout: two-cols-header
---

## What's a Tree?


::left::

<v-clicks>

**Structure**: either empty or a node linked to zero or more (disjoint) trees

![](/images/tree.excalidraw.png)

</v-clicks>

::right::

<v-clicks>

**Semantics**: a hierarchy (org, file system, DOM, ...)

```mermaid
graph
  / --- Applications --- Safari
  / --- Users --- visheshk --- Desktop
  / --- More[...]
  Applications --- MoreApps[...]
  Users --- MoreUsers[...]
  visheshk --- Downloads
  visheshk --- MoreForUser[...]
```

</v-clicks>

---
layout: two-cols-header
---

## Anatomy matching game

::left::

- `Safari` is a **child** of ... <v-click>`Applications`</v-click>
  
    <v-click>
    
    `Applications` is the **parent** of `Safari`
    </v-click>

- `Safari` is a **descendant** of ... <v-click>`/`</v-click>
  
    <v-click>
    
    `/` is an **ancestor** of `Safari`
    </v-click>
- `Applications` is a **sibling** of ... <v-click>`Users`</v-click>
- The **root** of the tree is ... <v-click>`/`</v-click>
- A **leaf** of the tree is ... <v-click>`Desktop`</v-click>
- An **internal** node of the tree is ...<v-click>`visheshk`</v-click>
- The **height** of the tree is ...<v-click>`3`</v-click>

::right::

```mermaid
graph
  / --- Applications --- Safari
  / --- Users --- visheshk --- Desktop
  / --- More[...]
  Applications --- MoreApps[...]
  Users --- MoreUsers[...]
  visheshk --- Downloads
  visheshk --- MoreForUser[...]
```
 

---
layout: image-right
image: /images/st.excalidraw.svg
---

## What's a search tree?

<v-clicks>

- *Structure*: tree with an **ordering constraint** 
  
  (to enable efficient search by eliminating subtrees)

- *Semantics*: an **ordered set** of keys
- Two main types of search trees:
  1. **Binary search trees**
     - for memory-based search
  2. **B trees** 
     - for disk-based search

</v-clicks>

---
layout: image-right
image: /images/bst.excalidraw.svg
background-size: 60%
---

## Binary Search Tree (BST)

<v-clicks>

1. A **binary tree** i.e. each node has at most 2 children
2. Each node contains a **key** (*comparable*)
3. The tree structure is constrained to have the following **ordering properties**

     1. A node's key is larger than the key of every node in its left subtree
     2. A node's key is smaller than the key of every node in its right subtree

</v-clicks>

---
layout: image-right
image: /images/bst.excalidraw.svg
background-size: 60%
---

## Ordering ⇔ Search

<v-clicks>

- Ordering enables search by reducing the search space at every step

- Reduce by how much?


1. Balanced case: 

    $$
    T(n) = T(\mathbf{n/2}) + O(1) \implies \boxed{T(n) = O(\lg n)}
    $$

2. Unbalanced case (worst): 
  
    $$
    T(n) = T(\mathbf{n - 1}) + O(1) \implies \boxed{T(n) = O(n)}
    $$


- General worst case: $\boxed{T(n) = O(\text{height})}$

</v-clicks>

---
layout: image-right
image: /images/bst.excalidraw.svg
background-size: 60%
---

## Vote
  
<Poll question="How can we improve the worst case?" :answers="['We can\'t, use another data structure instead', 'Disallow pathological insert order', 'After every insert/delete, make small structural changes to restore the balance in any unbalanced subtree', 'After every insert/delete, recreate the BST using an optimal insertion order']" correctAnswer=2 displayResults="poll" controlled=True clearable=True />


---
layout: image-right
image: /images/rotations.excalidraw.svg
background-size: 60%
---

## Auto Balancing Trees

<br>  

Worst case: $\boxed{T(n) = O(\text{height}) = O(\lg n)}$

<v-clicks>

  1. **AVL** Trees
     - height difference between left and right subtrees $\le 1$ for every node
     - e.g. AVL rotations for the pathological insertion order 1, 3, 4, 5, 7, 8:
  2. **Red-Black** Trees
     - color-based rule ensure height $\le 2 \lg n$
  3. ...

</v-clicks>

---

## Common Questions

- Find min/max, successor/predecessor, floor/ceiling
- Traversals
  - in order
  - pre order
  - post order
  - level order
- Kth smallest item

---
layout: two-cols-header
---

## Advanced: B Trees

::left::

<v-clicks>

- Large data volume => **secondary storage** (SSD/HDD)
- Latency rules of thumb

  | Operation          | Time (in nanoseconds) |
  | ------------------ | --------------------: |
  | CPU cycle          |                    ~1 |
  | Memory random read |                  ~100 |
  | SSD random read    |               ~10,000 |
  | HDD seek           |           ~10,000,000 |

</v-clicks>

::right::

<v-clicks>

- Changes the rules of the game: **minimize disk access**

- Binary search tree not good enough
  - Height for a billion records $\approx \lg 10^9 \approx 30$
  - Too many disk accesses!

</v-clicks>

---
layout: center
---

## Vote

<Poll question="How can we improve on a binary search tree to reduce disk accesses?" :answers="['We can\'t, use a non-tree structure instead', 'Increase the tree branching factor from 2 to higher to reduce the tree height', 'Use an AVL tree to keep the BST balanced', 'Store all the data contiguously on disk']" correctAnswer=1 displayResults="poll" controlled=True clearable=True />
  
---
layout: image-right
image: /images/m-ary-height.excalidraw.svg
background-size: 100%
---

## Increase Branching

Height of balanced m-ary tree:

 $\log_M N = \frac{\log_2 N}{\log_2 M} = \frac{\text{height of balanced BST}}{\log_2 M}$

|    M | Height reduction factor |
| ---: | ----------------------: |
|    2 |                       1 |
|    4 |                       2 |
|   64 |                       6 |
|  256 |                       8 |

---
layout: two-cols-header
---

## B-Tree

<img src="/images/btree.excalidraw.svg" style="width: 600; height: auto;" />

e.g. order 5 or 5-ary tree

::left::

<Transform :scale="0.8">
<v-clicks>

1. Each node represents a disk block (~4 KiB)
2. Each non-leaf node contains up to $M - 1$ keys and $M$ links (block addresses of children nodes)

   - Key $i$ is the smallest key in child $i+1$
   - If a key is 32 bytes, then 
     - <small>$32(M-1) +4M \le 4 \times 2^{10} \implies M \le 115$</small>

</v-clicks>
</Transform>

::right:: 

<Transform :scale="0.8">
<v-clicks>

3. Each leaf node stores the key-value records and contains up to $L$ records

   - If a record is 256 bytes, then 
     - <small>$256L \le 4 \times 2^{10} \implies L \le 16$</small>

4. All non-leaf nodes (except root) have between $\lceil M/2 \rceil$ and $M$ children

</v-clicks>
</Transform>

---

## Summary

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
