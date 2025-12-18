# [CSD436:](./index.md) Lists

- [CSD436: Lists](#csd436-lists)
  - [What's A List?](#whats-a-list)
  - [List Data Types](#list-data-types)
  - [Random \> Array](#random--array)
  - [Random \> ArrayBacked \> ArrayList](#random--arraybacked--arraylist)
  - [Random \> ArrayBacked \> ArrayList \> Circular](#random--arraybacked--arraylist--circular)
  - [Random \> ArrayBacked \> String](#random--arraybacked--string)
  - [Sequential \> LinkedList](#sequential--linkedlist)
  - [Sequential \> Iterator](#sequential--iterator)


## What's A List?

> A **list** is a sequence of values (of the same type)

Examples:
- List of Integers: `[6, 42, -18, 7, -999]`
- List of Strings: `["to", "be", "or", "not", "to", "be"]`
- List of Rectangles: `[r1, r2, r7, r4, r3]` (where `r1, r2,` etc. are references to Rectangle instances)

---

## List Data Types

1. Random Access List
   1. Array (fixed size)
   2. Array-backed
      1. ArrayList (dynamically sized)
      2. String (array of characters) 
2. Sequential Access Lists
   1. LinkedList (4 variants)

    |                   | Head | Tail |
    | ----------------- | ---- | ---- |
    | **Singly-linked** | ✅    | ✅    |
    | **Doubly-linked** | ✅    | ✅    |

   2. Iterator pattern (related) 

---

## Random > Array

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

- When to use:

|                                             | Array        |
| ------------------------------------------- | ------------ |
| get/set at index $i$                        | $O(1)$ ✅     |
| insert/delete at index $i$<br>with shifting | $O(n)$ ❌     |
| find item $x$ (unsorted)                    | $O(n)$ ❌     |
| find item $x$ (sorted)                      | $O(\lg n)$ ✅ |

---

## Random > ArrayBacked > ArrayList

- Usage

    ```java
    // java
    List<Character> a = new ArrayList<>();
    a.add('c');
    char x = a.get(0);
    ```

- Implementation sketch

    ```java
    // java
    class ArrayList<T> {
        ...

        private Object[] items;
        private int size; 
    }
    ```

---

- Resizing
  - On insert, if full, allocate larger array (e.g. 2x) and copy items
  - Optionally, on delete, if too empty, allocate smaller array (e.g. 0.5x) and copy items

    ![](images/resize.excalidraw.png)

---

- Use when you need an array with dynamic resizing and efficient add/delete at the end
  - e.g. can implement a LIFO stack with it

|                                             | Array        | ArrayList            |
| ------------------------------------------- | ------------ | -------------------- |
| get/set at index $i$                        | $O(1)$ ✅     | $O(1)$ ✅             |
| insert/delete at index $i$<br>with shifting | $O(n)$ ❌     | $O(n)$ ❌             |
| insert/delete at end                        | -            | $O(1)$ ✅ (amortized) |
| find item $x$ (unsorted)                    | $O(n)$ ❌     | $O(n)$ ❌             |
| find item $x$ (sorted)                      | $O(\lg n)$ ✅ | $O(\lg n)$ ✅         |

--- 

## Random > ArrayBacked > ArrayList > Circular

- Implementation sketch

    ```java
    // java
    class ArrayList<T> {
        ...

        private Object[] items;
        private int front;
        private int back; 
    }
    ```

- Use when you need an array with dynamic resizing and efficient add/delete at **both ends**
  - e.g. can implement a FIFO queue with it

|                                             | Array        | ArrayList            | ArrayList (circular) |
| ------------------------------------------- | ------------ | -------------------- | -------------------- |
| get/set at index $i$                        | $O(1)$ ✅     | $O(1)$ ✅             | $O(1)$ ✅             |
| insert/delete at index $i$<br>with shifting | $O(n)$ ❌     | $O(n)$ ❌             | $O(n)$ ❌             |
| insert/delete at end                        | -            | $O(1)$ ✅ (amortized) | $O(1)$ ✅ (amortized) |
| insert/delete at beginning                  | -            | $O(n)$ ❌             | $O(1)$ ✅ (amortized) |
| find item $x$ (unsorted)                    | $O(n)$ ❌     | $O(n)$ ❌             | $O(n)$ ❌             |
| find item $x$ (sorted)                      | $O(\lg n)$ ✅ | $O(\lg n)$ ✅         | $O(\lg n)$ ✅         |

---

## Random > ArrayBacked > String

- Usage

    ```java
    // java
    String a = new String("hello");
    char c = a.charAt(0);
    ```

- Use like an array of characters
  - Note: immutable in Java

---

## Sequential > LinkedList 

> The $i^{th}$ element can be accessed only by starting at the beginning of the list and accessing each element until the $i^{th}$ element

<div class='columns'>
    <div>

- Implementation sketch

    ```java
    //java
    class LinkedList<T> {
        ...
        private static class Node<T> {
            private T value;
            private Node<T> next;
            private Node<T> prev; // for doubly-linked variant
        }

        private Node<T> head;
        private Node<T> tail; // for head + tail variant
    }
    ```

    </div>
    <div>

    |                          | insert at head | delete at head | insert at tail | delete at tail | insert at given node | delete at given node |
    | ------------------------ | -------------- | -------------- | -------------- | -------------- | -------------------- | -------------------- |
    | singly-linked, head-only | O(1)           | O(1)           | O(n)           | O(n)           | O(n)                 | O(n)                 |
    | singly-linked, head+tail | O(1)           | O(1)           | O(1)           | O(n)           | O(n)                 | O(n)                 |
    | doubly-linked, head-only | O(1)           | O(1)           | O(n)           | O(n)           | O(1)                 | O(1)                 |
    | doubly-linked, head+tail | O(1)           | O(1)           | O(1)           | O(1)           | O(1)                 | O(1)                 |
    </div>
</div>

![](images/node.excalidraw.png)

![](images/linked-list.excalidraw.png)

![](images/tail-linked-list.excalidraw.png)

![](images/doubly-linked-list.excalidraw.png)

![](images/tail-doubly-linked-list.excalidraw.png)

---

**Insert/Delete at Head**

<div class='columns'>

![](images/insert.excalidraw.png)

![](images/delete.excalidraw.png)

</div>

---

|                                             | Array        | ArrayList            | ArrayList (circular) | Linked List (double w/ tail) |
| ------------------------------------------- | ------------ | -------------------- | -------------------- | ---------------------------- |
| get/set at index $i$                        | $O(1)$ ✅     | $O(1)$ ✅             | $O(1)$ ✅             | $O(n)$ ❌                     |
| insert/delete at index $i$<br>with shifting | $O(n)$ ❌     | $O(n)$ ❌             | $O(n)$ ❌             | $O(n)$ ❌                     |
| insert/delete at given node                 | -            | -                    | -                    | $O(1)$ ✅                     |
| insert/delete at end                        | -            | $O(1)$ ✅ (amortized) | $O(1)$ ✅ (amortized) | $O(1)$ ✅                     |
| insert/delete at beginning                  | -            | $O(n)$ ❌             | $O(1)$ ✅ (amortized) | $O(1)$ ✅                     |
| find item $x$ (unsorted)                    | $O(n)$ ❌     | $O(n)$ ❌             | $O(n)$ ❌             | $O(n)$ ❌                     |
| find item $x$ (sorted)                      | $O(\lg n)$ ✅ | $O(\lg n)$ ✅         | $O(\lg n)$ ✅         | -                            |

## Sequential > Iterator

- Iterator pattern
  - To iterate over sequential-access lists
  - But can also use for any collection if sequential access is all that's needed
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

    - Interface

        ```java
        public interface Iterable<E> {
            ...

            Iterator<T> iterator();

            ...
        }

    - Can also use Java's foreach loops on Iterables

---


