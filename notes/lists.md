# [CSD436:](./index.md) Lists

- [CSD436: Lists](#csd436-lists)
  - [What's A List?](#whats-a-list)
  - [Types Of Lists](#types-of-lists)
    - [Static Array](#static-array)
    - [Dynamic Array](#dynamic-array)
    - [Circular Array](#circular-array)
      - [Activity: Circular Array](#activity-circular-array)
      - [Activity: Choose Array Type](#activity-choose-array-type)
    - [LinkedList](#linkedlist)
  - [Iterator Pattern](#iterator-pattern)
  - [Activity: All List Types](#activity-all-list-types)

---

## What's A List?

> A **list** is a sequence of values (of the same type)

- "sequence" => positions matters
- Examples:
  - List of Integers: `[6, 42, -18, 7, -999]`
  - List of Strings: `["to", "be", "or", "not", "to", "be"]`
  - List of Rectangles: `[r1, r2, r7, r4, r3]` (where `r1, r2,` etc. are references to Rectangle instances)

---

## Types Of Lists

<div class='columns'>
  <div>

**Arrays**

1. Static
2. Dynamic
3. Circular
   1. Static
   2. Dynamic

  </div>
  <div>

**Linked Lists**
1. Singly-linked
2. Doubly-linked

  </div>
</div>


---

### Static Array

<div class='columns'>
  <div>

![](images/array.excalidraw.svg)

  </div>
  <div>

- Built-in data type in many languages (notable exceptions python, lisp, scheme, ...)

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

  </div>
</div>

---

**When to use an array?**

<div class='columns'>
  <div>

![](images/array.excalidraw.svg)


- Random access to a fixed number of items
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

### Dynamic Array

<div class='columns'>
  <div>
  
![](images/array-dynamic.excalidraw.svg)

  </div>
  <div>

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

  </div>
</div>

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

### Circular Array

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

#### Activity: Circular Array

<div class='columns'>
  <div>

Q1. A circular array has a capacity of 5. It contains 3 items. The front item is at index 4. At which index is the back item?

1. 0
2. 1
3. 2
4. 3
5. 4

  </div>
  <div>

  ![](images/pollev.excalidraw.png) 

  </div>
</div>

---

<div class='columns'>
  <div>

Q2. Which one of the following states of a circular array denotes that the list is completely full?

1. front = 2, back = 3
2. front = 2, back = 0
3. front = 2, back = 1
4. front = 2, back = 2

  </div>
  <div>

  ![](images/pollev.excalidraw.png) 

  </div>
</div>

---

#### Activity: Choose Array Type

<div class='columns'>
  <div>

Q1. Interview: 'Implement a stack (LIFO: push/pop at one end).' Best choice?

1. static array
2. dynamic array
3. static circular array
4. dynamic circular array

  </div>
  <div>

  ![](images/pollev.excalidraw.png) 

  </div>
</div>

---

<div class='columns'>
  <div>

Q2. Interview: 'Implement a queue (FIFO: add back, remove front).' Best choice?

1. static array
2. dynamic array
3. static circular array
4. dynamic circular array

  </div>
  <div>

  ![](images/pollev.excalidraw.png) 

  </div>
</div>

---

<div class='columns'>
  <div>

Q3. Interview: 'Track last 10 user actions for undo. When 11th action occurs, oldest is lost.' Best choice?

1. static array
2. dynamic array
3. static circular array
4. dynamic circular array

  </div>
  <div>

  ![](images/pollev.excalidraw.png) 

  </div>
</div>

---

<div class='columns'>
  <div>

Q4. Interview: 'Store exactly 1000 high scores (sorted). Support get by index, no insertions/deletions.' Best choice?

1. static array
2. dynamic array
3. static circular array
4. dynamic circular array

  </div>
  <div>

  ![](images/pollev.excalidraw.png) 

  </div>
</div>

---

### LinkedList 

- Node
  
  ![](images/node.excalidraw.png)

- Singly-linked

  ![](images/linked-list.excalidraw.png)

- Doubly-linked

  ![](images/tail-doubly-linked-list.excalidraw.png)

- Less useful variants
  - singly-linked w/ head+tail
  - doubly-linked w/ head-only

- Salient properties
  1. Sequential access

      The $i^{th}$ element can be accessed only by starting at the beginning of the list and accessing each element until the $i^{th}$ element

  2. Non-contiguous memory (perf implications)

  3. Dynamic size 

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

- Most similar to dynamic circular array
  - Linked list is better for space efficiency and consistent performance (not amortized)
  - Dynamic circular array is better only when random access is needed 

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

**Common Interview Questions**

- Linked lists used to be a common staple of interviews a while ago
- Not so much any more
- For posterity, here are some famous problems

  1. Reverse a linked list
  2. Determine whether a linked list has a loop (hint: racing pointers)
  3. Merge two sorted linked lists
  4. Find the middle of a linked list (hint: racing pointers)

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

## Activity: All List Types

<div class='columns'>
  <div>

Q1. Interview: 'When would you definitely choose a linked list over any array variant?' Best answer?

1. When you need O(1) insertion/deletion at the beginning of the list
2. When you need O(1) insertion/deletion after an arbitrary item that the code has a reference to
3. When memory isn't a concern
4. When you don't need random access

  </div>
  <div>

  ![](images/pollev.excalidraw.png) 

  </div>
</div>

---

<div class='columns'>
  <div>


Q2. Interview: 'Compare cache performance: array vs linked list for sequential access.' Which is faster and why?

1. Linked list - less data per node
2. Array - contiguous memory exploits CPU cache
3. Same - both are O(n)
4. Depends on data size

  </div>
  <div>

  ![](images/pollev.excalidraw.png) 

  </div>
</div>

---

<div class='columns'>
  <div>


Q3. Interview: 'Implement a hash table with collision handling via chaining.' What do you use for collision chains?

1. Dynamic Arrays
2. Singly-Linked Lists
3. Doubly-Linked Lists
4. Circular Arrays

  </div>
  <div>

  ![](images/pollev.excalidraw.png) 

  </div>
</div>

---

<div class='columns'>
  <div>


Q4. Interview: 'Given a sorted array and sorted linked list, which is faster for finding if value X exists?'

1. Array is faster - O(log n) vs O(n)
2. Linked list is faster - O(1) traversal
3. Both are O(n)
4. Depends on size

  </div>
  <div>

  ![](images/pollev.excalidraw.png) 

  </div>
</div>

---

<div class='columns'>
  <div>


Q5. You implement a task queue with frequent add-back and remove-front operations. Interviewer asks: 'Which type of list is best for this?'

1. Singly-linked list with head and tail pointers
2. Doubly-linked list with head and tail pointers
3. Dynamic circular array
4. Static circular array

  </div>
  <div>

  ![](images/pollev.excalidraw.png) 

  </div>
</div>

---