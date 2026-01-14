# [CSD436:](./index.md) Techniques

- [CSD436: Techniques](#csd436-techniques)
  - [Problem Solving Tips](#problem-solving-tips)
    - [Case study 1](#case-study-1)
    - [Case study 2](#case-study-2)
    - [Other Tips](#other-tips)
  - [Algorithmic Techniques](#algorithmic-techniques)
    - [Dynamic Programming](#dynamic-programming)
    - [Greedy Algorithms](#greedy-algorithms)
    - [Divide And Conquer](#divide-and-conquer)

---

## Problem Solving Tips

### Case study 1

> Given two rectangles, determine whether they overlap. Each rectangle is specified as $[x, y, w, h]$ where $(x, y)$ are the coordinates of the top left vertex, $w$ is the width and $h$ is the height. 

![](./images/rectangles_diagram.png)

(I was asked this question in a 1997 Microsoft interview)

---

1. **Solve simpler problem first** and then generalize to the full problem later

   - Simpler problem: lines instead of rectangles
     - Given two horizontal lines, determine whether they overlap. Each line is specified as $[x, w]$ where $x$ is the coordinate of the left point of the line and $w$ is the width of the line.
     - Given two vertical lines, determine whether they overlap. Each line is specified as $[y, h]$ where $y$ is the coordinate of the top point of the line and $h$ is the height of the line.

2. **Manually work through examples**

   - You know how to do things you don't know you know
      - Binary search in a physical dictionary
      - Insertion sort on a hand of playing cards
   - When do two horizontal lines overlap? 

- Solution for horizontal/vertical lines?
- Generalization to rectangles?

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

### Case study 2

> Print all permutations of a string with unique characters.

1. **Solve the problem for a base case** and see if the solution can be built using prior solutions

   - This naturally leads to recursive solutions

```
Test string: "algorithm"
P("a")    = {"a"}
P("al")   = {"al", "la"}
P("alg")  = For each string in P("al"), insert "g" in each location
          = {"alg", "agl", "gal", "lag", "lga", "gla"}        
```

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

### Other Tips

1. **Best Conceivable Runtime** (BCR)

   - Sometimes you can figure out an optimal bound on the runtime
   - Use that to guide your progress towards an efficient solution

    ```
    e.g. find kth largest/smallest among N unsorted items.
    BCR is O(N) because you have to inspect every item.
    ```

2. **Datastructures Brainstorm**

   - Run through a list of datastructures, apply each one, and see which one works

    ```
    e.g. consider all list variants when you need a list
    ```

---

## Algorithmic Techniques

### Dynamic Programming

- Remember prior results if multiple recursive calls for same arguments

<div class='columns'>
  <div>

```java
int fibonacciBad(int n) {
  if (n <= 1) {
    return 1;
  }
  return fibonacci(n - 1) + fibonacci(n - 2);
}
```

```math
\begin{align*}
T(n) &= T(n - 1) + T(n - 2) + 1 \\
\implies T(n) &= O\left( \frac{1 + \sqrt{5}}{2}\right)^n \\

\end{align*}
```

  </div>
  <div>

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

```math
\begin{align*}
T(n) &= O(n) \\
\end{align*}
```

  </div>
</div>

---

> Problem: make change for some amount of money using the minimum number coins in the currency

- Basic idea (using the "base case" problem solving technique):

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
---

### Greedy Algorithms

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

  | Algorithm               | Time                                       | Notes                                           |
  | ----------------------- | ------------------------------------------ | ----------------------------------------------- |
  | recursive (not dynamic) | $O(\text{(coins.length)}^\text{amount})$   | exponential (not feasible)                      |
  | recursive (dynamic)     | $O(\text{(coins.length)} * \text{amount})$ | polynomial (feasible)                           |
  | greedy                  | $O(\text{coins.length})$                   | linear (fastest, but not necessarily min coins) |

---

**Other Greedy Examples**

- Approximate bin packing (exact algorithm is exponential in the number of items)

  ```java
  // Min number of bins (each capacity 1) to fit items with specified sizes (each <=1)
  int numBins(double[] sizes) { ... }
  ```

  - Online
    - Next fit
    - First fit
    - Best fit
  - Offline
    - First fit decreasing
    - Best fit decreasing
- Huffman codes for file compression
  - Higher the frequency of a character, fewer the bits used for encoding
  - A tree is used for the encoding with leaves being characters and left/right branches being 0/1

---

### Divide And Conquer

- Divide: smaller sub problems are solved recursively
- Conquer: the sub solutions are used to construct the full solution

Typical recurrence:

```math
T(n) = 2 T(n/2) + n = O(n \lg n)
```

Examples:
- Quicksort, mergesort
  - $n \lg n$
- Max subsequence
  - $n^3, n^2, \boxed{n \lg n}, n$
- Quick select kth smallest item
  - $T(n) = T(n/2) + n = O(n)$

---