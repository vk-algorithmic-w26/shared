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

#  Sorting

---
layout: two-cols-header
---

## Overview

> Sorting is the rearranging of a list of items into an ascending order based on a specified comparison of items in the list

::left::

Example:
- Unsorted list of strings: 

  `["to", "be", "or", "not", "to", "be"]`
- Sorted list of strings based on lexicographical comparison:

  `["be", "be", "not", "or", "to", "to"]`

::right::

Why is sorting important?
1. Users expect it for convenience
   - e.g. emails sorted in reverse chronological order
   - e.g. contacts sorted alphabetically
2. Sorted lists can facilitate faster algorithms for certain problems
   - e.g. search

---
layout: two-cols-header
---

## Binary Search

::left::

![alt text](/images/binary-search.excalidraw.png)

---
layout: two-cols-header
---

## Sorting Algorithms

::left::

- Based on comparing items
  - $O(n^2)$
     - **Insertion Sort**
     - Others (Bubble Sort, Selection Sort, ...)
  - $O(n \lg n)$
     - **Quicksort**
     - **Merge Sort**
     - Others (Heap Sort, Timesort, Introsort, ...)

::right::

- Based on item structure: $O(n)$
  - **Counting Sort**
  - Others (Radix Sort, Bucket Sort, ...)
---
layout: section
---

## $O(n^2)$ Sorting

---
layout: two-cols-header
---

## Insertion Sort

::left::

- Analogy: in a game of cards how you typically sort the cards in your hand
![alt text](/images/card-sort.excalidraw.png)
::right::

```java
<T> void insertionSort(ArrayListList<T> list, Comparator<T> comparator) {
  for (int i = 1; i < list.size(); i++) {
    // Place [i] into [0]...[i-1]
    T itemToInsert = list.getElement(i);
    for (int j = i - 1; j >= 0; j--) {
        // Compare with next largest sorted item.
        T sortedItem = list.getElement(j);
        if (comparator.compare(sortedItem, itemToInsert) <= 0) {
            // The itemToInsert is in its correct place.
            break;
        }

        // Swap.
        list.setElement(j + 1, sortedItem);
        list.setElement(j, itemToInsert);
    }
  }
}
```

- Can also implement for sequentially accessed linked-lists
- Faster than "faster" algorithms for small n (< 10)

---

## Insertion Sort Performance

- Best case: sorting an already sorted list
  - The inner loop will terminate on the first comparison
  - $O(n)$
- Worst case: sorting a reverse-sorted list
  - The inner loop will terminate on the last comparison
  - $1 + 2 + 3 + ... + (n-1) = \frac{n(n-1)}{2} \rightarrow O(n^2)$
- Average case: sorting a random list
  - The while loop will terminate after half the elements
  - $\frac{1}{2} (1 + 2 + 3 + ... + (n-1)) = \frac{n(n-1)}{4} \rightarrow O(n^2)$

---
layout: two-cols-header
---

## Bubble Sort

- Compare and swap adjacent items until the largest bubbles to the right
- Repeat for the remaining items

e.g. $[6, 3, 8, 1, 5]$

<hr>

::left::

- Pass 1
  - $[\underbrace{6, 3}, 8, 1, 5]$
  - $[3, \underbrace{6, 8}, 1, 5]$
  - $[3, 6, \underbrace{8, 1}, 5]$
  - $[3, 6, 1, \underbrace{8, 5}]$
  - $[3, 6, 1, 5, \boxed{8}]$

::right::
- Pass 2
  - $[\underbrace{3, 6}, 1, 5, \boxed{8}]$
  - $[3, \underbrace{6, 1}, 5, \boxed{8}]$
  - $[3, 1, \underbrace{6, 5}, \boxed{8}]$
  - $[3, 1, 5, \boxed{6}, \boxed{8}]$
- And so on
---

## Selection Sort

- Find min starting at index 0 and swap with index 0
- Find min starting at index 1 and swap with index 1
- And so on

e.g. $[6, 3, 8, 1, 5]$

<hr>
<br>

1. $[\boxed{1}, 3, 8, \underline{6}, 5]$
2. $[\boxed{1}, \boxed{3}, 8, 6, 5]$
3. $[\boxed{1}, \boxed{3}, \boxed{5}, 6, \underline{8}]$
4. $[\boxed{1}, \boxed{3}, \boxed{5}, \boxed{6}, 8]$
5. $[\boxed{1}, \boxed{3}, \boxed{5}, \boxed{6}, \boxed{8}]$

---
layout: section
---

## $O(n \lg n)$ Sorting

---
layout: two-cols-header
---

## Quicksort

::left::

- Divide-and-conquer algorithm
  - Pick a pivot item
  - Partition: move smaller items to the left of the pivot and larger items to the right of the pivot
    - Pivot is in its final position
  - Recursively quicksort each side

<Transform :scale=0.8>

- Average case
  - $T(n) = 2 T(n/2) + O(n)$
    
  $\implies T(n) = O(n \lg n)$
- Worst case (pivot is smallest/largest)
  - $T(n) = T(n - 1) + O(1)$

  $\implies T(n) = O(n^2)$

</Transform>

::right::

- Pivot selection strategy
  - Last item: bad
  - Random item: good
  - Median of three: good
  - Median of medians: mostly theoretical


---
layout: two-cols-header
---

## More Quicksort

::left::

e.g. $[6, 3, 8, 1, 5]$

1. pivot = 5 (swap pivot into last pos)
2. partition:

   - $[\underset{\underset{l}{\uparrow}}{6}, 3, 8, \underset{\underset{r}{\uparrow}}{1}, 5]$
   - $[1, \underset{\underset{r}{\uparrow}}{3}, \underset{\underset{l}{\uparrow}}{8}, 6, 5]$
   - $[1, 3, \boxed{5}, 8, 6]$

3. Recurse on $[1,3]$ and $[8, 6]$

::right::

```java
void quicksort(int[] arr, int lo, int hi) {
    if (lo >= hi) return;
    int p = partition(arr, lo, hi);
    quicksort(arr, lo, p - 1);
    quicksort(arr, p + 1, hi);
}

/** Picks a pivot, partitions around it, and returns index of pivot. */
int partition(int[] arr, int lo, int hi) {
  ...
}

// call with:
quicksort(arr, 0, arr.length - 1);
```

---
layout: two-cols-header
---

## Merge Sort

::left::

- Divide-and-conquer algorithm
  - Split input into two halves
  - Recursively merge-sort each half
  - Merge the two sorted sublists
- $T(n) = 2 T(n/2) + O(n)$ 
  
  $\implies T(n) = O(n \lg n)$

- $O(n)$ space problem
  - Merging requires a temporary buffer to hold the merged results

::right::

- Better than quicksort
  - $O(n \lg n)$ worst case guarantee
  - Stable (equal items maintain their original relative order)
- Worse than quicksort
  - $O(n)$ space vs $O(\lg n)$ recursion stack for quicksort
  - Quicksort is cache-efficient making it faster in practice



---
layout: section
---

## $O(n)$ Sorting

---
layout: two-cols-header
---

## Counting Sort

::left::

- Constraint
  - All values within a range $[0, k]$
- Strategy
  - Allocate a count array of size $k + 1$
  - Tally up occurrences
  - Reconstruct sorted list from tallies
- Performance
  - Time: $O(n + k)$
  - Space: $O(k)$
- Best used when $k$ is small compared to $n$

::right::

- Input: `[4, 2, 2, 8, 3, 3, 1]`, Range: `0 to 8`
- Tally:
  $[\underset{0}{0}, \underset{1}{1}, \underset{2}{2}, \underset{3}{2}, \underset{4}{1}, \underset{5}{0}, \underset{6}{0}, \underset{7}{0}, \underset{8}{1}]$
- Reconstruct:
  - one 1, two 2, two 3, one 4, one 8
  - $[1, 2, 2, 3, 3, 4, 8]$

layout: two-cols-header
---
layout: two-cols-header
---

## Radix Sort

::left::

- Constraint
  - All values within a fixed number of digits $d$
- Strategy
  - Sort based on least significant digit, using a stable sort
    - e.g. stable variant of counting sort
  - Then repeat with the next digit
- Performance
  - Time: $O(d \times n) = O(n)$
  - Space: $O(n)$
- Best used when $d$ is small compared to $n$

::right::

- Input: $[170, 45, 75, 90, 802, 24, 2, 66]$
- Ones digit
  -  $[170, 90, 802, 2, 24, 45, 75, 66]$
- Tens digit
  - $[802, 2, 24, 45, 66, 170, 75, 90]$
- Hundreds digit
  - $[2, 24, 45, 66, 75, 90, 170, 802]$

---
layout: two-cols-header
---

## Sort Summary

::left::

- Based on comparing items
  - $O(n^2)$
     - **Insertion Sort**
     - Others (Bubble Sort, Selection Sort, ...)
  - $O(n \lg n)$
     - **Quicksort**
     - **Merge Sort**
     - Others (Heap Sort, Timesort, Introsort, ...)

::right::

- Based on item structure: $O(n)$
  - **Counting Sort**
  - Others (Radix Sort, Bucket Sort, ...)