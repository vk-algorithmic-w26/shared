# [CSD436:](./index.md) Lists

- [CSD436: Lists](#csd436-lists)
  - [What's A List?](#whats-a-list)
  - [Array](#array)
  - [Dynamic Array](#dynamic-array)
  - [Circular Array](#circular-array)
  - [LinkedList](#linkedlist)
  - [Iterator Pattern](#iterator-pattern)


## What's A List?

> A **list** is a sequence of values (of the same type)

- sequence => positions matters
- Examples:
  - List of Integers: `[6, 42, -18, 7, -999]`
  - List of Strings: `["to", "be", "or", "not", "to", "be"]`
  - List of Rectangles: `[r1, r2, r7, r4, r3]` (where `r1, r2,` etc. are references to Rectangle instances)

---

## Array

![](images/array.excalidraw.svg)

- Built-in data type in most (all?) languages

    ```java
    // java
    int[] b = new int[4];
    b[0] = 6;
    int x = b[0];
    ```

- Memory layout
  - fixed-size, contiguous, byte-addressable

```
Memory Address    byte[]           int[]            Rectangle[]
                 (1 byte each)   (4 bytes each)   (8 bytes each - references)
┌──────────────┬──────────────┬────────────────┬─────────────────────────┐
│  0x1000      │  arr[0] = 5  │  arr[0] = 42   │  arr[0] = ref → 0x2000  │
├──────────────┼──────────────┼────────────────┼─────────────────────────┤
│  0x1001      │  arr[1] = 8  │      ...       │         ...             │
├──────────────┼──────────────┼────────────────┼─────────────────────────┤
│  0x1002      │  arr[2] = 3  │      ...       │         ...             │
├──────────────┼──────────────┼────────────────┼─────────────────────────┤
│  0x1003      │  arr[3] = 7  │      ...       │         ...             │
├──────────────┼──────────────┼────────────────┼─────────────────────────┤
│  0x1004      │  arr[4] = 1  │  arr[1] = 17   │         ...             │
├──────────────┼──────────────┼────────────────┼─────────────────────────┤
│  0x1005      │  arr[5] = 9  │      ...       │         ...             │
├──────────────┼──────────────┼────────────────┼─────────────────────────┤
│  0x1006      │              │      ...       │         ...             │
├──────────────┼──────────────┼────────────────┼─────────────────────────┤
│  0x1007      │              │      ...       │         ...             │
├──────────────┼──────────────┼────────────────┼─────────────────────────┤
│  0x1008      │              │  arr[2] = 99   │  arr[1] = ref → 0x2100  │
├──────────────┼──────────────┼────────────────┼─────────────────────────┤
│  0x1009      │              │      ...       │         ...             │
├──────────────┼──────────────┼────────────────┼─────────────────────────┤
│  0x100A      │              │      ...       │         ...             │
├──────────────┼──────────────┼────────────────┼─────────────────────────┤
│  0x100B      │              │      ...       │         ...             │
├──────────────┼──────────────┼────────────────┼─────────────────────────┤
│  0x100C      │              │  arr[3] = 5    │         ...             │
└──────────────┴──────────────┴────────────────┴─────────────────────────┘
```

---

**When to use an array?**

<div class='columns'>
  <div>

![](images/array.excalidraw.svg)


- Random access to items
  - Sort
  - Binary search
  - Palindrome/Reversal (strings as arrays)
  - ...

  </div>
  <div>

|                               | Array                 |
| ----------------------------- | --------------------- |
| `length`                      | fixed                 |
| `get/set` $i^\text{th}$       | $O(1) \checkmark$     |
| `find` item x (unsorted)      | $O(n)$                |
| `find` item $x$ (sorted)      | $O(\lg n) \checkmark$ |
| `add/remove` at end           | -                     |
| `add/remove` at start         | -                     |
| `add/remove` at $i^\text{th}$ | -                     |

  </div>
</div>

---

## Dynamic Array

![](images/array-dynamic.excalidraw.svg)

```java
  // java
  List<Character> a = new ArrayList<>();
  a.add('C');
  char x = a.get(0);
  ```

- Resizing
  - On insert, if full, allocate larger array (e.g. 2x) and copy items
  - Optionally, on delete, if too empty, allocate smaller array (e.g. 0.5x) and copy items

    ![](images/array-grow.excalidraw.svg)

---

**When to use a dynamic array?**

<div class='columns'>
  <div>

![](images/array-dynamic.excalidraw.svg)


- Random access to items with variable number of items
  - LIFO stack
  - ...

  </div>
  <div>

|                               | Array                 | Dynamic Array         |
| ----------------------------- | --------------------- | --------------------- |
| `length`                      | fixed                 | dynamic $\checkmark$  |
| `get/set` $i^\text{th}$       | $O(1) \checkmark$     | $O(1) \checkmark$     |
| `find` item x (unsorted)      | $O(n)$                | $O(n)$                |
| `find` item $x$ (sorted)      | $O(\lg n) \checkmark$ | $O(\lg n) \checkmark$ |
| `add/remove` at end           | -                     | $O(1) \checkmark$     |
| `add/remove` at start         | -                     | $O(n)$                |
| `add/remove` at $i^\text{th}$ | -                     | $O(n)$                |

  </div>
</div>

---

## Circular Array

![](images/array-circular.excalidraw.svg)

- `back = (front + size - 1) % length`
- Can be fixed-length or dynamic length (based on use case)

<div class='columns'>
  <div>

`addFront('A')`

![](images/array-circular-front.excalidraw.svg)

  </div>
  <div>

`addBack('D')`

![](images/array-circular-back.excalidraw.svg)

  </div>
</div>

---

**When to use a circular array?**

<div class='columns'>
  <div>

![](images/array-circular.excalidraw.svg)


- Random access to items with efficient add/remove on both ends
  - FIFO queue (dynamic length)
  - Last N (fixed length)
  - ...

  </div>
  <div>

|                               | Array                 | Dynamic Array         | Circular Array             |
| ----------------------------- | --------------------- | --------------------- | -------------------------- |
| `length`                      | fixed                 | dynamic $\checkmark$  | fixed/dynamic $\checkmark$ |
| `get/set` $i^\text{th}$       | $O(1) \checkmark$     | $O(1) \checkmark$     | $O(1) \checkmark$          |
| `find` item x (unsorted)      | $O(n)$                | $O(n)$                | $O(n)$                     |
| `find` item $x$ (sorted)      | $O(\lg n) \checkmark$ | $O(\lg n) \checkmark$ | $O(\lg n) \checkmark$      |
| `add/remove` at end           | -                     | $O(1) \checkmark$     | $O(1) \checkmark$          |
| `add/remove` at start         | -                     | $O(n)$                | $O(1) \checkmark$          |
| `add/remove` at $i^\text{th}$ | -                     | $O(n)$                | $O(n)$                     |

  </div>
</div>

---

![alt text](<images/Screenshot 2025-12-22 at 11.26.58 AM.png>)

---

![alt text](<images/Screenshot 2025-12-22 at 11.29.20 AM.png>)

---

## LinkedList 

> The $i^{th}$ element can be accessed only by starting at the beginning of the list and accessing each element until the $i^{th}$ element

- Node
  
  ![](images/node.excalidraw.png)

- Singly-linked

  ![](images/linked-list.excalidraw.png)

- Doubly-linked

  ![](images/tail-doubly-linked-list.excalidraw.png)

- Less useful variants
  - singly-linked w/ head+tail
  - doubly-linked w/ head-only

---

**Insert/Delete at Head**

<div class='columns'>

![](images/insert.excalidraw.png)

![](images/delete.excalidraw.png)

</div>

---

**When to use a linked list?**

<div class='columns'>
  <div>

![](images/tail-doubly-linked-list.excalidraw.png)


- Sequential access is ok, variable number of items, efficient add/remove
  - FIFO queue
  - Hash table collision list
  - ...

  </div>
  <div>

|                               | Array                 | Dynamic Array         | Circular Array             | Singly-linked List   | Doubly-linked List   |
| ----------------------------- | --------------------- | --------------------- | -------------------------- | -------------------- | -------------------- |
| `length`                      | fixed                 | dynamic $\checkmark$  | fixed/dynamic $\checkmark$ | dynamic $\checkmark$ | dynamic $\checkmark$ |
| `get/set` $i^\text{th}$       | $O(1) \checkmark$     | $O(1) \checkmark$     | $O(1) \checkmark$          | $O(n)$               | $O(n)$               |
| `find` item x (unsorted)      | $O(n)$                | $O(n)$                | $O(n)$                     | $O(n)$               | $O(n)$               |
| `find` item $x$ (sorted)      | $O(\lg n) \checkmark$ | $O(\lg n) \checkmark$ | $O(\lg n) \checkmark$      | $O(n)$               | $O(n)$               |
| `add/remove` at end           | -                     | $O(1) \checkmark$     | $O(1) \checkmark$          | $O(n)$               | $O(1) \checkmark$    |
| `add/remove` at start         | -                     | $O(n)$                | $O(1) \checkmark$          | $O(1) \checkmark$    | $O(1) \checkmark$    |
| `add/remove` at $i^\text{th}$ | -                     | $O(n)$                | $O(n)$                     | $O(n)$               | $O(n)$               |
| `add/remove` at node          | -                     | -                     | -                          | $O(n)$               | $O(1) \checkmark$    |

  </div>
</div>

---

## Iterator Pattern

- Use for any collection if sequential access is all that's needed
- Also useful for large lists whose items can be determined lazily
  - e.g. next permutation
- Iterator pattern in Java

    - Usage: 
    
        ```java
        List<Integer> l = ....;
        Iterator<Integer> it = l.iterator();
        while (it.hasNext()) {
            Integer k = it.next();
            ...
        }
        ```

    - Interfaces

        ```java
        public interface Iterable<E> {
            Iterator<T> iterator();
            ...
        }
        ```

        ```java
        public interface Iterator<E> {
            boolean hasNext();
            E next();
            void remove();
            ...
        }
        ```

    - Can also use Java's foreach loops on Iterables

---

![alt text](<images/Screenshot 2025-12-22 at 12.10.41 PM.png>)

---