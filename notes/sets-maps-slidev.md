---
theme: neversink
neversink_slug: 'Vishesh Khemani'
addons:
  - slidev-component-poll
drawings:
  presenterOnly: true
---

#  Sets/Maps

Play along at https://slides.visheshk.org

<QRCode value="https://slides.visheshk.org" :size="100" />

<Poll 
  question="Are you able to play along?"
  :answers="['yes']"
  :correct="0"
  displayResults="poll" controlled=True  clearable=True />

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
- `Value remove(key)`: returns whether removed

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

## Aside: Consistent Hashing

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
- Leads to $1/N$ of the keys rehashing 

<img src="/images/consistent-hashing.excalidraw.svg" />

</v-clicks>
