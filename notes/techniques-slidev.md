---
theme: neversink
neversink_slug: 'Vishesh Khemani'
addons:
  - slidev-component-poll
drawings:
  presenterOnly: true
---

#  Techniques

Play along at <br>
https://slides.visheshk.org

<QRCode value="https://slides.visheshk.org" :size="100" />

<Poll question="Are you able to play along?" :answers="['Yes']" correctAnswer=0 displayResults="poll" controlled=True clearable=True />

---
hideInToc: true
---

## Topics

<br>
<Toc minDepth=2 maxDepth=3 />


---
layout: section
---

## Problem Solving Tips
<Link to="2">(Back to topics)</Link>

---

### Case Study: Overlapping Rectangles

> Given two rectangles, determine whether they overlap.
> 
> Each rectangle is specified as $[x, y, w, h]$ where $(x, y)$ are the coordinates of the top left vertex, $w$ is the width and $h$ is the height. 

<img src="/images/rectangles_diagram.png" width="60%" />

(I was asked this question in a 1997 Microsoft interview)

---
layout: two-cols
---

::left::

<AdmonitionType type="tip">

Solve simpler problem, then generalize to full problem
</AdmonitionType>

<v-clicks>

- Simpler problem: lines instead of rectangles
 - Given two horizontal lines, determine whether they overlap
   - Each line is specified as $[x, w]$ where $x$ is the coordinate of the left point of the line and $w$ is the width of the line
 - Given two vertical lines, determine whether they overlap
   - Each line is specified as $[y, h]$ where $y$ is the coordinate of the top point of the line and $h$ is the height of the line.

</v-clicks>

::right::

<v-clicks>

<AdmonitionType type="tip">

Manually work through examples
</AdmonitionType>

- You know how to do things you don't know you know
    - Binary search in a physical dictionary
    - Insertion sort on a hand of playing cards
- When do two horizontal/vertical lines overlap? 
- Solution for horizontal/vertical lines?
- Generalization to rectangles?

</v-clicks>

<!--
```java
boolean isOverlapping(Line l1, Line l2) {
  if (l1.x > l2.x) {
    Line t = l2;
    l2 = l1;
    l1 = t;
  }
  return (l1.x + l1.w) >= l2.x;
}
```

```java
boolean isOverlapping(Rectangle r1, Rectangle r2) {
  // Need to overlap both horizontally and vertically.

  // Check horizontal.
  if (r1.x > r2.x) {
    Rectangle t = r2;
    r2 = r1;
    r1 = t;
  }
  if ((r1.x + r1.w) < r2.x) {
    return false;  // no horizontal overlap
  }

  // Check vertical.
  if (r1.y > r2.y) {
    Rectangle t = r2;
    r2 = r1;
    r1 = t;
  }
  return (r1.y + r1.h) >= r2.y;
}
```
-->

---

### Case Study: Permutations

<v-clicks>

> Print all permutations of a string (assume all characters are unique).

<AdmonitionType type="tip">

Solve the problem for a base case, build solution from prior solutions
</AdmonitionType>

 - This naturally leads to recursive solutions

```
Test string: "algorithm"
P("a")    = {"a"}
P("al")   = {"al", "la"}
P("alg")  = For each string in P("al"), insert "g" in each location
          = {"alg", "agl", "gal", "lag", "lga", "gla"}        
```

</v-clicks>

<!--
```java
Set<String> permute(String s) {
  if (s.length() < 2) {
    return Set.of(s);
  }
  String head = s.substring(0, s.length() - 1);
  char tail = s.charAt(s.length() - 1);
  Set<String> headPermutations = permute(head);
  Set<String> result = new HashSet<>();
  for (String headPermutation : headPermutations) {
    for (int i = 0; i < s.length(); ++i) {
      StringBuilder sb = new StringBuilder();
      for (int j = 0; j < i; j++) {
        sb.append(headPermutation.charAt(j));
      }
      sb.append(tail);
      for (int j = i; j < (s.length() - 1); j++) {
        sb.append(headPermutation.charAt(j));
      }
      result.add(sb.toString());
    }
  }
  return result;
}
```
-->

---
layout: two-cols-header
---

### More Tips

::left::

<v-clicks>

<AdmonitionType type="tip">

Use the "best conceivable runtime" to guide progress towards an efficient solution
</AdmonitionType>

- e.g. find kth largest/smallest among N unsorted items
- BCR is O(N) because you have to inspect every item.

</v-clicks>

::right::

<v-clicks>

<AdmonitionType type="tip">

Datastructures brainstorm
</AdmonitionType>

-  e.g. consider all list variants (static/dynamic array, circular array, single/double linked lists) when you need a list

</v-clicks>

---
layout: section
---

## Algorithmic Techniques
<Link to="2">(Back to all topics)</Link>


---
layout: two-cols-header
---

### Dynamic Programming

- Remember prior results if repeated recursive calls for same arguments

::left::

<v-clicks>

```java
int fibonacciBad(int n) {
  if (n <= 1) {
    return 1;
  }
  return fibonacci(n - 1) + fibonacci(n - 2);
}
```

$$
\begin{align*}
T(n) &= T(n - 1) + T(n - 2) + 1 \\
\implies T(n) &= O\left( \frac{1 + \sqrt{5}}{2}\right)^n \\

\end{align*}
$$

</v-clicks>

::right::

<v-clicks>

```java
int fibonacciGood(int n) {
  if (n <= 1) {
    return 1;
  }
  if (f[n] == 0) {
    f[n] = fibonacci(n - 1) + fibonacci(n - 2);
  }
  return f[n];
}
```

$$
\begin{align*}
T(n) &= O(n) \\
\end{align*}
$$

</v-clicks>

---

#### Case Study: Money Change

<v-clicks>

> Make change for some amount of money using the minimum number coins/bills using denominations in a currency

- Basic idea (using the "base case" problem solving tip):

  ```java
  int solve(int amount, int[] coins) {
    ...  // base cases

    minCoins = amount;
    for (int coin : coins) {
      int numCoins = 1 + solve(amount - coin);
      if (numCoins < minCoins) {
        minCoins = numCoins;
      }
    }
    return minCoins;
  }
  ```

- Runtime $O(\text{(coins.length)}^\text{amount})$
- Avoid duplicate work in recursive calls by using dynamic programming
  - Runtime $O(\text{coins.length} * \text{amount})$ with dynamic programming

</v-clicks>

---
layout: two-cols-header
---

### Greedy Algorithms

::left::

<v-clicks>

- At each step make the best choice for that step
- Sometimes gives the optimal result
- At other times gives a good enough result for a problem that would otherwise take too long to solve

> Problem: make change for some amount of money using a small number coins in the currency though not necessarily the minimum number of coins

- Basic idea with runtime of O(coins.length):

  ```java
  int solveGreedy(int amount, int[] coins /* sorted desc */) {
    int numCoins = 0;
    for (int coin : coins) {
      int num = amount / coin;
      numCoins += num;
      amount -= num * coin;
    }
    return numCoins;
  }
  ```
</v-clicks>

::right::

<v-clicks>
<Transform :scale="0.8">


| Algorithm               | Time                                       | Notes                                           |
| ----------------------- | ------------------------------------------ | ----------------------------------------------- |
| recursive (not dynamic) | $O(\text{(coins.length)}^\text{amount})$   | exponential (not feasible)                      |
| recursive (dynamic)     | $O(\text{(coins.length)} * \text{amount})$ | polynomial (feasible)                           |
| greedy                  | $O(\text{coins.length})$                   | linear (fastest, but not necessarily min coins) |

</Transform>
</v-clicks>

---

#### Other Greedy Examples

<v-clicks>

1. Approximate **bin packing** (exact algorithm is exponential in the number of items)

  ```java
  // Min number of bins (each capacity 1) to fit items with specified sizes (each <=1)
  int numBins(double[] sizes) { ... }
  ```

2. **Huffman codes** for file compression
  - Higher the frequency of a character, fewer the bits used for encoding
  - A tree is used for the encoding
    -  leaves are characters
    -  left/right branches are 0/1

</v-clicks>

---
layout: two-cols-header
---

### Divide And Conquer

::left::

<v-clicks>

- Divide: smaller sub problems are solved recursively
- Conquer: the sub solutions are used to construct the full solution

Typical recurrence:

$$
T(n) = 2 \times T\left(\frac{n}{2}\right) + n = O(n \lg n)
$$

</v-clicks>

::right::

<v-clicks>

Examples:

- Quicksort, mergesort
  - $n \lg n$
- Max subsequence
  - $n^3, n^2, \boxed{n \lg n}, n$
- Quick select kth smallest item
  - $T(n) = T(n/2) + n = O(n)$

</v-clicks>

---
hideInToc: true
---

## Topics

<br>
<Toc minDepth=2 maxDepth=3 />