---
theme: neversink
neversink_slug: 'Vishesh Khemani'
drawings:
  presenterOnly: true
---

# CSD436
## Algorithmic Problem Solving

A summary of key concepts (with the help of my TA, Claude)

---
hideInToc: true
---

## Topics

<Transform :scale=0.8>

<br>
<Toc minDepth=2 maxDepth=2 />

</Transform>

---
layout: section
---

## Technical Interviews

---

### Goals

<div class="grid grid-cols-3 gap-4 text-sm">
<div>

**Company's Goal**
> Hire the best candidate
- Based on experience, data, and recommendations across interviewers
- Errs toward *false negatives* (letting good candidates go) over false positives

</div>
<div>

**Interviewer's Goal**
> Assess core competencies
  1. Communication
  2. Problem-solving
  3. Data structures & algorithms
  4. Coding
  5. Design, testing, ...

</div>
<div>

**Your Goal**
> Give them good data
- *Think aloud* — share your thought process
- *Manage time* — cover all competencies
- *Progress not perfection* — offer reasonable solutions, improve iteratively
- *Full picture* — one bad interview rarely breaks the loop

</div>
</div>

---

### Interview Structure

| Duration | Topic |
| -------- | ----- |
| ~5m | Introductions |
| ~5m | Discuss a resume item |
| ~30m | Solve a technical problem |
| ~5m | Questions for the interviewer |

**The technical problem section:**
1. Comprehend and clarify the question
2. Offer solution ideas — progress toward an efficient solution
3. Sketch design details before coding
4. Code up the solution (language of your choice, whiteboard style)

---
layout: section
---

## Big O

---

### What is Big O?

- Describes the **order of growth** of runtime as a function of problem size $n$
  - $O(f(n))$
- Simplification rules:
  1. Keep only the **leading term**: $n^2 + 2n + 3 \rightarrow n^2$
  2. Drop coefficients: $6n^2 \rightarrow n^2$

$$
\frac{\text{runtime}(n_2)}{\text{runtime}(n_1)} \approx \frac{f(n_2)}{f(n_1)} \text{ for large } n
$$

---

### Common Big Os

|  | Name | Doubling ratio | Example |
| --- | ---- | -------------- | ------- |
| $O(1)$ | constant | 1 | print "Hello" |
| $O(\log n)$ | logarithmic | ~1 | binary search |
| $O(n)$ | linear | 2 | single loop |
| $O(n \log n)$ | linearithmic | ~2 | mergesort |
| $O(n^2)$ | quadratic | 4 | insertion sort |
| $O(2^n)$ | exponential | $2^n$ | all subsets |

> **Exponential = effectively impossible** even for modest inputs on a supercomputer

---

### Recursive Runtimes

**Unroll the recurrence, find max $k$, plug in:**

| Recurrence | Unrolling | Result |
| --- | --- | --- |
| $T(n) = T(n-1) + 1$ | factorial | $O(n)$ |
| $T(n) = 2T(n/2) + n$ | mergesort | $O(n \lg n)$ |
| $T(n) = 2T(n/2) + 1$ | find-max | $O(n)$ |
| $T(n) = T(n/2) + 1$ | binary search | $O(\lg n)$ |

---

### Best / Worst / Average Case

| Case | Description | Use when |
| ---- | ----------- | -------- |
| Best | Fastest possible | Rarely useful |
| Average | Expected on random inputs | Typical performance |
| Worst | Slowest possible | Upper bound guarantee |

**Amortized cost** — average cost per operation over a *sequence* of operations

- Dynamic array doubling: each resize copies $O(n)$, but amortized insertion is $O(1)$
- Additive growth (+k) gives amortized $O(n)$ — bad!

---
layout: section
---

## Lists

---

### List Types at a Glance

|  | Static Array | Dynamic Array | Circular Array | Singly-linked | Doubly-linked |
| --- | --- | --- | --- | --- | --- |
| `length` | fixed | dynamic ✓ | fixed/dynamic ✓ | dynamic ✓ | dynamic ✓ |
| `get/set` $i$th | $O(1)$ ✓ | $O(1)$ ✓ | $O(1)$ ✓ | $O(n)$ | $O(n)$ |
| `find` (sorted) | $O(\lg n)$ ✓ | $O(\lg n)$ ✓ | $O(\lg n)$ ✓ | $O(n)$ | $O(n)$ |
| `add/remove` end | — | $O(1)$ ✓ | $O(1)$ ✓ | $O(n)$ | $O(1)$ ✓ |
| `add/remove` start | — | $O(n)$ | $O(1)$ ✓ | $O(1)$ ✓ | $O(1)$ ✓ |
| `add/remove` at node | — | — | — | $O(n)$ | $O(1)$ ✓ |

---

### Choosing a List Type

| Use case | Best choice |
| -------- | ----------- |
| Random access, fixed size | Static array |
| LIFO stack | Dynamic array |
| FIFO queue | Dynamic circular array |
| Last N items (rolling window) | Static circular array |
| Efficient insert/delete at arbitrary node | Doubly-linked list |
| Hash table collision chains | Singly-linked list |

> Arrays have better **cache performance** than linked lists for sequential access (contiguous memory)

> Linked lists are better for **space efficiency** and **consistent** (non-amortized) performance

---

```mermaid
graph
  subgraph Lists
    DynamicArray
    CircularArray
    SinglyLinkedList
    DoublyLinkedList
  end

  Node
  SinglyLinkedList --> Node
  DoublyLinkedList --> Node
```
---
layout: section
---

## Queues

---

### Three Queue Types

| Queue Type | Policy | Implementations | `enqueue` | `dequeue` |
| --- | --- | --- | --- | --- |
| **LIFO Stack** | Last in, first out | Dynamic array or Singly-linked (head only) | $O(1)$ | $O(1)$ |
| **FIFO Queue** | First in, first out | Circular array or Singly-linked (head + tail) | $O(1)$ | $O(1)$ |
| **Priority Queue** | Min/max first out | Heap-ordered complete binary tree | $O(\lg n)$ | $O(\lg n)$ |

---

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

### Priority Queue (Heap)

**Implementation:** complete binary tree stored as a dynamic array

- Parent of $a[i]$: $a[\lfloor(i-1)/2\rfloor]$
- Left child: $a[2i+1]$, Right child: $a[2i+2]$
- Height = $O(\lg n)$

**Operations:**
- `enqueue`: add as last leaf, heapify **up** → $O(\lg n)$
- `dequeue`: remove root, move last leaf to root, heapify **down** → $O(\lg n)$
- **Build heap** from $n$ items: $O(n)$ (not $O(n \lg n)$)

**Classic problems:** top-K elements, merge K sorted lists, event-driven simulations

---
layout: section
---

## Sets & Maps

---

### The Search Problem

| | **Set** | **Map** |
| --- | --- | --- |
| Definition | Collection of unique keys | Unique keys → associated values |
| Core ops | `add`, `contains`, `remove` | `put`, `get`, `remove` |
| Example | `{1, 5, 6, 2}` | `{"zara": 1234, "susan": 5678}` |

> A `Set` is a `Map` with bogus values — implementations are essentially the same

**What doesn't work:** unsorted lists $O(n)$ search, sorted arrays $O(n)$ put/remove

---

### HashMap / HashSet

- Divide keys into $m$ buckets using a **hash function**: `Math.abs(key.hashCode() % m)`
- Each bucket: unordered linked list, sequential search → $O(c)$ where $c = N/m$
- Want $c < 10$ ⟹ keep $m > N/10$; dynamically resize as needed

| Operation | Average | Worst |
| --- | --- | --- |
| `put` / `get` / `remove` | $O(1)$ | $O(n)$ |

**Hash function requirements:** deterministic, equality-consistent, uniform distribution, fast

---

### TreeMap / TreeSet (Balanced BST)

- **BST ordering:** left subtree < node < right subtree
- Balanced height = $O(\lg n)$ ⟹ all ops $O(\lg n)$
- Auto-balancing via **rotations**: AVL trees (height diff ≤ 1), Red-Black trees (height ≤ $2\lg n$)

| | HashMap | TreeMap |
| --- | --- | --- |
| Key requirement | hashable | comparable |
| `put/get/remove` | $O(1)$ avg | $O(\lg n)$ |
| Ordered iteration | ✗ | ✓ |

**Classic problems:** two sum, contains duplicate, anagrams (frequency counting)

---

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
layout: section
---

## Tries

---
layout: two-cols-header
---

### BST vs Trie

::left::

- Binary tree
- Stores keys that are comparable
- Constraint: left-subtree < node < right-subtree
- Each node stores a key

<Transform :scale=0.7>

```mermaid
graph TD
    car --- cap
    car --- cat
    cap --- can
    cap --- r1
    cat --- cart
    cat --- con
    style r1 fill:none,stroke:none,color:transparent
    linkStyle 3 stroke:none
```

</Transform>

::right::

- Order |alphabet| tree
- Stores keys that are strings over an alphabet
- Constraint: child $i$ iff key with next letter $i$
- Each node stores whether path to it is a key

<Transform :scale=0.6>

```mermaid
graph TD
    root --- c_["c"] --- a_["a"] --- n_["n"]
    a_ --- p_["p"]
    a_ --- r_["r"] --- t_cart["t"]
    a_ --- t_["t"]
    c_ --- o_["o"] --- n_con["n"]

    style n_ fill:#ff0,stroke:#333,stroke-width:3px
    style p_ fill:#ff0,stroke:#333,stroke-width:3px
    style r_ fill:#ff0,stroke:#333,stroke-width:3px
    style t_cart fill:#ff0,stroke:#333,stroke-width:3px
    style t_ fill:#ff0,stroke:#333,stroke-width:3px
    style n_con fill:#ff0,stroke:#333,stroke-width:3px
```

</Transform>

---
layout: two-cols-header
---

### Trie Node

e.g. for the alphabet {a, b, ..., z}

::left::

```java
class Node {
    Node[] children = new Node[26];
    boolean isEnd;
}
```

::right::

```mermaid
graph TD
    node["isEnd: bool"]
    node -- a --> ca["..."]
    node -- b --> cb[null]
    node -- "..." --> etc["..."]
    node -- z --> cz[null]

    style cb fill:none,stroke:#999,color:#999
    style cz fill:none,stroke:#999,color:#999
```

---
layout: two-cols-header
---

### Trie Insert / Find / Delete

::left::

```java
void insert(Node root, String word) {
    Node cur = root;
    for (char c : word.toCharArray()) {
        int i = c - 'a';
        if (cur.children[i] == null)
            cur.children[i] = new Node();
        cur = cur.children[i];
    }
    cur.isEnd = true;
}

boolean find(Node root, String word) {
    Node cur = root;
    for (char c : word.toCharArray()) {
        int i = c - 'a';
        if (cur.children[i] == null)
            return false;
        cur = cur.children[i];
    }
    return cur.isEnd;
}
```

::right::

```java
// Returns true if node can be pruned
boolean delete(Node node, String word, int d) {
    if (node == null) return false;
    if (d == word.length()) {
        if (!node.isEnd) return false;
        node.isEnd = false;
        return isEmpty(node);
    }
    int i = word.charAt(d) - 'a';
    if (!delete(node.children[i], word, d + 1))
        return false;
    node.children[i] = null;
    return !node.isEnd && isEmpty(node);
}
```

- If the node is a leaf → prune it
- If the node is shared → only unmark `isEnd`

---

### Trie Complexity

| Operation | Time | Notes |
|-----------|------|-------|
| `insert(word)` | $O(k)$ | $k$ = word length |
| `find(word)` | $O(k)$ | |
| `delete(word)` | $O(k)$ | |
| `startsWith(prefix)` | $O(k)$ | $k$ = prefix length |

| | Space |
|--|--|
| Trie | $O(n \cdot k)$ worst case, less with shared prefixes |
| Node | $O(\|\Sigma\|)$ per node, $\|\Sigma\|$ = alphabet size |

> All operations are **independent of $n$** — only depend on the length of the query string

**Classic problems:** auto-complete, spell-checker, find valid words in a letter grid

---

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
    Trie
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
  Trie --> Node
```

---
layout: section
---

## Sorting

---

### Sorting Algorithms

<Transform :scale=0.7>

| Algorithm | Strategy | Time (avg) | Time (worst) | Space | Notes |
| --- | --- | --- | --- | --- | --- |
| **Insertion Sort** | Compare & swap | $O(n^2)$ | $O(n^2)$ | $O(1)$ | Best: $O(n)$; faster than $O(n \lg n)$ for small $n$ |
| **Bubble Sort** | Swap adjacent | $O(n^2)$ | $O(n^2)$ | $O(1)$ | |
| **Selection Sort** | Find min, swap | $O(n^2)$ | $O(n^2)$ | $O(1)$ | |
| **Quicksort** | Divide & conquer | $O(n \lg n)$ | $O(n^2)$ | $O(\lg n)$ | Cache-efficient; use random/median-of-3 pivot |
| **Merge Sort** | Divide & conquer | $O(n \lg n)$ | $O(n \lg n)$ | $O(n)$ | Stable; $O(n \lg n)$ guaranteed |
| **Counting Sort** | Structure-based | $O(n + k)$ | — | $O(k)$ | Values in range $[0, k]$ |
| **Radix Sort** | Structure-based | $O(d \times n)$ | — | $O(n)$ | Fixed number of digits $d$ |

> Comparison-based sorting lower bound: $\Omega(n \lg n)$

</Transform>

---

### Quicksort vs Merge Sort

| | Quicksort | Merge Sort |
| --- | --- | --- |
| Worst case | $O(n^2)$ (bad pivot) | $O(n \lg n)$ ✓ |
| Space | $O(\lg n)$ stack ✓ | $O(n)$ buffer |
| Stable | ✗ | ✓ |
| Cache performance | ✓ (in-place) | slower |

**Pivot selection for Quicksort:** avoid last item; prefer random or median-of-three

**Recurrence:** $T(n) = 2T(n/2) + O(n) \implies O(n \lg n)$ average; $T(n) = T(n-1) + O(n) \implies O(n^2)$ worst

---
layout: section
---

## Graphs

---

### Graph Basics

> Pairwise connections/relationships between entities

| **Graph** | **Vertices** | **Edges** |
| --- | --- | --- |
| Web | web page | link |
| Transportation | intersection | road |
| Social | person | relationship |
| Software | module | call |

- **Linked list** = directed, connected, acyclic graph; each node has ≤1 in/out edge
- **Tree** = undirected, connected, acyclic graph

---

### Graph Implementations

| | Adjacency Set | Adjacency Matrix |
| --- | --- | --- |
| Structure | `Map<V, Set<V>>` | $\|V\| \times \|V\|$ boolean matrix |
| Space | $O(\|V\| + \|E\|)$ ✓ | $O(\|V\|^2)$ |
| Edge lookup | $O(1)$ avg | $O(1)$ |
| Best for | Sparse graphs ✓ | Dense graphs |

> Most real-world graphs are **sparse** → prefer adjacency set

---

### BFS vs DFS

| | **BFS** | **DFS** |
| --- | --- | --- |
| Data structure | FIFO Queue | LIFO Stack |
| Order | Level by level (breadth) | As deep as possible first |
| State | `visiting` + `visited` sets | `visiting` + `visited` sets |
| Time / Space | $O(\|V\| + \|E\|)$ | $O(\|V\| + \|E\|)$ |
| Uses | Shortest path (unweighted), connected components | Cycle detection, connected components, topological sort |

---

### Common Graph Algorithms & Interview Questions

<Transform :scale=0.7>

| Problem | Algorithm |
| --- | --- |
| "Can you reach B from A?" | BFS or DFS |
| Shortest path (unweighted) | BFS |
| Shortest path (weighted, non-negative) | Dijkstra |
| Shortest path (negative weights) | Bellman-Ford |
| Detect cycle | DFS with visiting/visited state |
| Task scheduling with prerequisites | Topological sort (DAG) |
| Minimum cost to connect all nodes | Kruskal's (Union-Find) |
| Word ladder / implicit graph | BFS |
| Clone a graph | BFS + HashMap (node → clone) |

</Transform>

---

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
    Trie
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
  Graph --> SetsOrMaps
  Trie --> Node
```

---
layout: section
---

## Algorithmic Techniques

---

### Problem Solving Tips

1. **Solve a simpler problem first**, then generalize
   - e.g. overlapping rectangles → overlapping lines first
2. **Manually work through examples**
   - You know how to do things you don't know you know
3. **Solve base case, build from prior solutions**
   - Naturally leads to recursive / DP solutions
4. **Use the Best Conceivable Runtime (BCR)** to guide toward efficient solutions
   - e.g. find kth largest among N items → BCR is $O(N)$
5. **Data structures brainstorm** — consider all variants

---

### Dynamic Programming

> Remember prior results to avoid redundant recursive calls

**Fibonacci example:**

| Naive recursion | With memoization |
| --- | --- |
| $T(n) = T(n-1) + T(n-2) + 1$ | Compute each subproblem once |
| $O\!\left(\phi^n\right)$ exponential | $O(n)$ linear |

**Money change problem:**
- Recursive: $O(\text{coins}^\text{amount})$ — exponential
- With DP: $O(\text{coins} \times \text{amount})$ — polynomial

---

### Greedy Algorithms

> At each step, make the locally optimal choice

- Sometimes gives the **global optimum** (e.g. money change with standard currencies)
- Sometimes gives a **good-enough approximation** (e.g. bin packing)

| Algorithm | Time | Notes |
| --- | --- | --- |
| Recursive (no DP) | $O(\text{coins}^\text{amount})$ | Exponential — not feasible |
| Recursive (DP) | $O(\text{coins} \times \text{amount})$ | Polynomial — feasible |
| Greedy | $O(\text{coins})$ | Linear — fastest, not always optimal |

**Other examples:** Huffman codes (file compression), approximate bin packing

---

### Divide and Conquer

> Divide into sub-problems → solve recursively → conquer by combining

Typical recurrence: $T(n) = 2 \times T(n/2) + n = O(n \lg n)$

| Problem | Recurrence | Result |
| --- | --- | --- |
| Mergesort / Quicksort | $2T(n/2) + n$ | $O(n \lg n)$ |
| Find-max | $2T(n/2) + 1$ | $O(n)$ |
| Binary search | $T(n/2) + 1$ | $O(\lg n)$ |
| Quickselect (kth smallest) | $T(n/2) + n$ | $O(n)$ |

---
layout: section
---

## Bits

---
layout: two-cols-header
---

### Data Representation

::left::

- All data types are represented as bits

Java:

<Transform :scale="0.7">

| Type | Bits | Range |
|------|------|-------|
| `byte` | 8 | -128 to 127 |
| `short` | 16 | -32,768 to 32,767 |
| `int` | 32 | $-2^{31}$ to $2^{31}-1$ |
| `long` | 64 | $-2^{63}$ to $2^{63}-1$ |
| `float` | 32 | IEEE 754 |
| `double` | 64 | IEEE 754 |
| `char` | 16 | 0 to 65,535 (unsigned) |
| `boolean` | JVM-defined | `true`/`false` |

</Transform>

::right::

- 32-bit `float`: `[1 sign][8 exponent][23 mantissa]`
  - $(-1)^{\text{sign}} \times 1.\text{mantissa} \times 2^{\text{exp} - 127}$
- Integers use **two's complement**:
  - negate: flip all bits, add 1
  - MSB has place value $-2^{31}$ (for a 32-bit int)

  e.g. `-3` as an 8-bit int:
  ```
  3  =  0000 0011
  ~3  =  1111 1100   (flip)
  -3  =  1111 1101   (+1)
  ```

---

### Bitwise Operators

| Operator | Java | Example | Result |
|----------|------|---------|--------|
| AND | `a & b` | `5 & 3` | $0101_2 \land 0011_2 = 0001_2 = 1$ |
| OR | `a \| b` | `5 \| 3` | $0101_2 \lor 0011_2 = 0111_2 = 7$ |
| XOR | `a ^ b` | `5 ^ 3` | $0101_2 \oplus 0011_2 = 0110_2 = 6$ |
| NOT | `~a` | `~5` | $\lnot 0101_2 = 1010_2 = 10$ |
| Left shift | `a << n` | `1 << 3` | $0001_2 \ll 3 = 1000_2 = 8$ |
| Right shift (signed) | `a >> n` | `-8 >> 1` | $1000_2 \gg 1 = 1100 = -4$ |
| Right shift (unsigned) | `a >>> n` | `-8 >>> 1` | $1000_2 \ggg 1 = 0100 = 4$ |

---
layout: two-cols-header
---

### Bit Masks

> Bitmask = integer used to select, set, clear, or toggle specific bits via bitwise operators

::left::

Example: value = `1010`, mask = `0011` (targets lower 2 bits)

| Pattern | Java | Result |
|---------|------|--------|
| Select masked bits | `value & mask` | `0010` |
| Set masked bits | `value \| mask` | `1011` |
| Clear masked bits | `value & ~mask` | `1000` |
| Toggle masked bits | `value ^ mask` | `1001` |

::right::

Common masks:
- `1 << i` (single bit i)
- `(1 << i) - 1` (lower i bits)
- `0xFF` (lower 8 bits)
- `0xFFFF` (lower 16 bits)

**Classic problems:** bit arrays (sort phone numbers), enumerate all subsets of $n$ items (iterate over all $n$-bit strings)

---
layout: section
---

## Math

---
layout: two-cols-header
---

### Arithmetic Sums

::left::

**Sum $1 + 2 + \ldots + n$**

$$\frac{n(n+1)}{2}$$

Why useful: nested loops where inner runs $i$ times → body runs $\frac{n(n+1)}{2}$ times → $O(n^2)$

::right::

**Sum $1 + 2 + 4 + \ldots + 2^n$**

$$2^{n+1} - 1$$

Why useful: counting nodes in a complete binary tree of height $h$ → $2^{h+1} - 1$ nodes → $O(2^h)$

---
layout: two-cols-header
---

### Counting

::left::

**Permutations** — arranging $k$ items from $n$ unique items (order matters):

$$\frac{n!}{(n-k)!}$$

Special case ($k = n$): $n!$ arrangements

::right::

**Combinations** — selecting $k$ items from $n$ unique items (order doesn't matter):

$$\binom{n}{k} = \frac{n!}{k!(n-k)!}$$

---

### Exponents & Logarithms

<div class="grid grid-cols-2 gap-4">
<div>

**Exponents** (key rules, $a,b \neq 0$):

$$a^m \cdot a^n = a^{m+n} \quad (a^m)^n = a^{mn}$$
$$\frac{a^m}{a^n} = a^{m-n} \quad a^{1/n} = \sqrt[n]{a}$$

A set of $n$ items has $2^n$ subsets; $2^{10} \approx 10^3$

</div>
<div>

**Logarithms** ($\log$ = $\log_2$ in CS):

$$\log(xy) = \log x + \log y \quad \log(x^k) = k\log x$$

- $\log_2 n$ = number of times you can halve $n$
- $\log_2 n$ = number of bits to represent $n$

| $n$ | $\log_2 n$ |
|-----|-----------|
| $2^{10} \approx 10^3$ | $10$ |
| $2^{20} \approx 10^6$ | $20$ |
| $2^{30} \approx 10^9$ | $30$ |

</div>
</div>

---

## Data Structures Summary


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
    Trie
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
  Graph --> SetsOrMaps
  Trie --> Node
```

