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

#  Tries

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
  Graph --> SetsOrMaps
```

---

## Trie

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
  style Trie fill:#ff0,stroke:#333
```

---
layout: two-cols-header
---

## BST vs Trie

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

## Trie Node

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

## Trie Insert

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
```

<br>

> The structure is independent of the order of key insertions!

<br>
<Transform :scale="0.7">

From the trenches:
- AWS S3 used a trie with object names as keys
  - Ordered list objects => bst or trie
  - Partition key-space => trie with longest-prefix terminal node determining the partition for a key
</Transform>

::right::

e.g. inserting `"car"` into an empty trie

```mermaid
graph TD
    root --> c_["c"] --> a_["a"] --> r_["r"]

    style r_ fill:#ff0,stroke:#333,stroke-width:3px
```

---
layout: two-cols-header
---

## Trie Find

::left::

```java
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
<v-clicks>

- `find("car")` → reaches `r`, `isEnd = true` ✓
- `find("ca")` → reaches `a`, `isEnd = false` ✗
- `find("card")` → `r` has no child `d` → `false` ✗

</v-clicks>

::right::


```mermaid
graph TD
    root --> c_["c"] --> a_["a"] --> r_["r"]

    style r_ fill:#ff0,stroke:#333,stroke-width:3px
```

---
layout: two-cols-header
---

## Trie Delete

::left::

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
- If the node is shared (has children or `isEnd`) → only unmark `isEnd`

::right::

<Transform :scale=0.7>

```mermaid
graph TD
    root --> c_["c"] --> a_["a"] --> r_["r"] --> t_["t"]
    style r_ fill:#ff0,stroke:#333,stroke-width:3px
    style t_ fill:#ff0,stroke:#333,stroke-width:3px
```


- `delete("cart")` → `t` is a leaf, prune it; `r` stays (`isEnd=true`)
- `delete("car")` → `r` has child `t`, just unmark `isEnd`

</Transform>

---

## Trie Complexity

<Transform :scale=0.9>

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


Key insight: all operations are **independent of $n$** (number of words stored) — only depend on the length of the query string.

</Transform>

---

## Common Trie Problems

Typically involve prefix searches

- Auto-complete
- Spell-checker
- Find valid words in a grid of letters
- ...

---