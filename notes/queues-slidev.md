---
theme: neversink
neversink_slug: 'Vishesh Khemani'
addons:
  - slidev-component-poll
drawings:
  presenterOnly: true
---

#  General Queues

Play along at https://slides.visheshk.org

<QRCode value="https://slides.visheshk.org" :size="100" />

<Poll 
  question="Are you able to play along?"
  :answers="['yes']"
  :correct="0"
  displayResults="poll" controlled=True  clearable=True />

---

## Main Types

<img src="/images/queues.excalidraw.svg" />

---
layout: two-cols-header
---

## LIFO Queue (Stack)

::left::

- Policy: Last In, First Out
- Mental model: stack of plates
- Main operations
  - `push(item)` (enqueue) in $O(1)$
  - `item pop()` (dequeue) in $O(1)$
  - `item top()` (peek) in $O(1)$

::right::

<img src="/images/lifo.excalidraw.svg" />

<v-click>
<Poll 
  question="Which of the following is NOT an efficient implementation"
  :answers="['Static array', 'Dynamic array', 'Singly-linked List (head-only)']"
  :correct="0"
  displayResults="poll" controlled=True  clearable=True />
</v-click>

---

## Stack Problems

1. Valid Parentheses - Check if a string of brackets/parentheses is properly balanced

    Example: `()[]{}` → valid, `([)]` → invalid

2. Min Stack - Design a stack that also supports retrieving the minimum element in O(1)

3. Evaluate postfix expressions

    Example: `2 1 + 2 * = 3 2 *  = 6`

4. Convert infix to postfix

5. Convert a recursive function to be non-recursive one using an explicit stack

    Example: inorder and preorder binary tree traversals

6. Others?

---
layout: two-cols-header
---

## FIFO Queue (Queue)

::left::

- Policy: First In, First Out
- Mental model: line up for tickets
- Main operations
  - `enqueue(item)` in $O(1)$
  - `item dequeue()` in $O(1)$
  - `item first()` (peek) in $O(1)$

::right::

<img src="/images/fifo.excalidraw.svg" />

<v-click>
<Poll 
  question="Which of the following is NOT an efficient implementation"
  :answers="['Dynamic Circular array', 'Dynamic array', 'Singly-linked List (head + tail)']"
  :correct="1"
  displayResults="poll" controlled=True  clearable=True />
</v-click>

---

## Queue Problems

1. Moving Average from Data Stream

   - Calculate moving average of last k elements in a stream
   - Use queue to maintain sliding window

2. Binary tree level-order traversal

3. Breadth-first-search in graphs

4. Shortest path in unweighted graph 

5. Others?

---
layout: two-cols-header
---

## Priority Queue (Heap)

::left::

- Policy (items must be comparable)

  1. Min-heap: lowest first out
  2. Max-heap: highest first out

- Main operations
  - `enqueue(item)` in $O(\lg n)$
  - `item dequeue()` in $O(\lg n)$
  - `item peek()` in $O(1)$

::right::

<img src="/images/heap.excalidraw.svg" />

<v-click>
<Poll 
  question="Which of the following is NOT an efficient implementation"
  :answers="['Static array', 'Dynamic array', 'Singly-linked List (head-only)']"
  :correct="0"
  displayResults="poll" controlled=True  clearable=True />
</v-click>

---
layout: two-cols-header
---

## Implementation

::left::

1. Complete binary tree

   - All levels are completely filled, except possibly the last level which is filled left to right
   - Height = $O(\lg n)$ worst case
   - Can be represented as a dynamic array with items in level-order
     - Parent of $a[i]: a[\lfloor \frac{i - 1}{2} \rfloor ]$
     - Left child of $a[i]: a[2i + 1]$
     - Right child of $a[i]: a[2i + 2]$

2. Heap ordering constraint 

    - Min: each node's value is <= all descendants
    - Max: each node's value is >= all descendants 


::right::

<img src="/images/heapImpl.excalidraw.svg" />

---
layout: two-cols-header
---

## PQ Methods

::left::

**Enqueue**:
1. Add as the next leaf: $O(1)$
2. Heapify up from the leaf to the root: $O(\lg n)$

**Dequeue**:
1. Remember root value: $O(1)$
2. Move last leaf into root: $O(1)$
3. Heapify down from the root through the path of smaller children: $O(\lg n)$

::right::

<img src="/images/heapOps.excalidraw.svg" />

---
layout: two-cols-header
---

## PQ Build

::left::

- Given n items, what's the runtime of heap-ordering them?
- Naive: insert each item into a heap => $O(n \lg n)$
- Optimal
  - Ignore level `h` (the leaves)
    - They don't violate heap ordering because they have no children
  - Heapify down level `h-1`, `h-2 `, ..., 0

::right::

<img src="/images/heapify.excalidraw.svg" />

---

| Level | \# Nodes | Max swaps per node | Total max swaps |
| --- | --- | --- | --- |
| $h$ | $n/2$ | 0 | 0 |
| $h-1$| $n/4$ | 1 | $n/4 \times 1$ |
| $h-2$| $n/8$ | 2 | $n/8 \times 2$ |
| $h-4$| $n/16$ | 3 | $n/16 \times 3$ |
| ... | ... | ... | ... |
| 0 | 1 | $h = \lg n$ | $1 \times \lg n$ |

$T(n) = n \times (\frac{1}{2^2} + \frac{2}{2^3} + \frac{3}{2^4} + ... + \frac{\lg n}{2^{\lg n}}) \lt n \times (\frac{1}{2^2} + \frac{2}{2^3} + \frac{3}{2^4} + ...) = n$

---

## PQ Problems

1. Largest/smallest K elements in an array
2. Merge K sorted lists
3. Event-driven simulations

4. Others?

---

## Summary

| Queue Type | Impls | `enqueue` | `dequeue` |
| --- | --- | --- | --- |
| LIFO Stack | Dynamic array or Singly-linked list with only head | O(1) | O(1) |
| FIFO Queue | Circular array or Single-linked list with head & tail | O(1) | O(1) |
| Priority Queue | Heap-ordered complete binary tree | $O(\lg n)$ | $O(\lg n)$ |