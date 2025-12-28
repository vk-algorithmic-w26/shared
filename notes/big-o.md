# [CSD436:](./index.md) Performance Analysis ("Big O")

- [CSD436: Performance Analysis ("Big O")](#csd436-performance-analysis-big-o)
  - [Case Study](#case-study)
    - [Activity](#activity)
  - [Recursive Runtimes](#recursive-runtimes)
    - [Activity](#activity-1)
  - [Common Big Os](#common-big-os)
    - [Polynomial vs Exponential](#polynomial-vs-exponential)
    - [N lg N vs N](#n-lg-n-vs-n)
  - [Best/Worst/Average Case](#bestworstaverage-case)
    - [Activity](#activity-2)
  - [Amortized Cost](#amortized-cost)
    - [Activity](#activity-3)

---

## Case Study

<div class='columns'>
  <div>

Q. Sort a list of integers between 0 (inclusive) and 1000 (exclusive).

  `[..., 42, 6, 901, ...] => [..., 6, ..., 42, ..., 901, ...]`

Possible solutions:

1. Use a *permutator* i.e. for each permutation of the list, if it's sorted then return it, otherwise continue
2. Use a *compare-and-swap* algorithm like insertion sort
3. Use a *divide-and-conquer* algorithm like quicksort or mergesort
4. Use a *counting array* i.e. for each integer $i$ increment the count at index $i$

  </div>
  <div>

Which one will you choose?

![](images/pollev.excalidraw.png)

  </div>
</div>

---

**How To Decide?**

1. **Measure**

    Code up each solution and measure runtimes for different list sizes and contents

2. **Predict**

    Analyze each algorithm to predict the runtimes for different list sizes and contents

--- 

**Measure**

- Implement each solution in a program like [Sorter.java](/code/java/Sorter.java)
- Measure runtimes for different list sizes (and contents)

|          N | Permutator $\times$ |    CAS |    DAQ | Counting $\checkmark$ |
| ---------: | ------------------: | -----: | -----: | --------------------: |
|         10 |                 1 s |      0 |      0 |                     0 |
|        100 |                   - |      0 |      0 |                     0 |
|      1,000 |                   - |   7 ms |      0 |                     0 |
|     10,000 |                   - | 148 ms |   2 ms |                  1 ms |
|    100,000 |                   - |  9.4 s |  14 ms |                  3 ms |
|  1,000,000 |                   - |      - | 106 ms |                  9 ms |
| 10,000,000 |                   - |      - | 786 ms |                 54 ms |

---

**Predict**

- But we want to know which solution to build before we build it!
- Calculate the runtime of each algorithm?

```math
T = \sum_i (c_i \times f_i) \\
c_i \text{ is the cost of running instruction i (system dependent)} \\
f_i \text{ is the frequency of running instruction i (system independent)} \\
```

<div class='columns'>

```java
List<Integer> countingSort() {
  int[] counter = new int[1000];  // c ~ R
  for (int value : items) {
      counter[value]++;  // c ~ 3 (read, increment, write), f = N
  }
  ArrayList<Integer> result = new ArrayList<>(items.size()); // c ~ N
  for (int i = 0; i < counter.length; i++) {
      for (int j = 0; j < counter[i]; j++) {
          result.add(i);  // c ~ 1 (write), f = N
      }
  }
  return result; // c ~ 1
}
```

```math
\begin{align*}
T &= R + 3N + N + N + 1\\
  &= 5N + R + 1 \\
S &= 4R + 4N \\
\end{align*}
```

</div>

- Tedious!

---

- Instead, calculate the *order of growth* of the runtime as a *function of the problem size*
- It denotes *how the runtime increase when the problem size increases*, for large problem sizes
- It is expressed using the **"Big O" notation**: $O(f(n))$
  - $n$ is the problem size
  - $f(n)$ is a function of $n$ 
- There are a few caveats on $f(n)$ that simplify the analysis
    
  1. Only keep the leading term (highest power) in $n$ 
     - e.g. $n^2 + 2n+ 3 \rightarrow n^2$
  2. Set the coefficient of the leading term to 1 (regardless of what the actual coefficient is)
     - e.g. $6n^2 \rightarrow n^2$

- The above caveats mean that although $f(n)$ doesn't specify the precise runtime of a program, it does specify the **ratio of runtimes** for two different **large problem sizes** (thereby justifying the name order-of-growth)
    - $\frac{\text{runtime}(n_2)}{\text{runtime}(n_1)} = \frac{f(n_2)}{f(n_1)}$ for large $n_1$ and $n_2$
- What about small problem sizes?
  - That's already fast, so no need to worry about it

---

<div class='columns'>

```java
List<Integer> countingSort() {
  int[] counter = new int[1000];
  for (int value : items) {
      counter[value]++;  
  }
  ArrayList<Integer> result = new ArrayList<>(items.size()); 
  for (int i = 0; i < counter.length; i++) {
      for (int j = 0; j < counter[i]; j++) {
          result.add(i);  
      }
  }
  return result;
}
```

```math
\begin{align*}
T &= O(R) + O(N) + O(N) + O(N) + O(1) &= O(R + N) \\
S &= O(R) + O(N) &= O(R + N) \\
\end{align*}
```

</div>

---

**Order Of Growth**

Also estimate actual runtime on a computer that can execute $10^{9}$ instructions per second i.e. 1 nanosecond per instruction

| Solution           | Runtime order-of-growth | Estimated computer runtime<br>for $n=10^6$ |
| ------------------ | ----------------------- | ------------------------------------------ |
| permutator         | $O(n \times n!)$        | $10^{5,565,696}$ years                     |
| compare-and-swap   | $O(n^2)$                | 17 minutes                                 |
| divide-and-conquer | $O(n \lg n)$            | 20 ms                                      |
| counting-array     | $O(n)$                  | 1 ms                                       |


(Age of universe is ~ $1.4 \times 10^{10}$ years)

So, we could have known up front that counting sort is the best solution and permutation sort is worthless!

---

### Activity

<div class='columns'>
  <div>

**Runtime -> Big O**

Two algorithms solve the same problem:

Algorithm A: Runtime = 100n operations
Algorithm B: Runtime = n² operations

What is the Big-O runtime of each?
1. $O(100n), O(n^2)$
2. $O(n), O(n)$
3. $O(n), O(n^2)$
4. Not possible to tell

  </div>
  <div>

![](images/pollev.excalidraw.png)

  </div>
</div>

---

<div class='columns'>
  <div>

**Doubling Ratio**

Two algorithms solve the same problem:

Algorithm A: Runtime = 100n operations
Algorithm B: Runtime = n² operations

How much longer does each algorithm take to run when $n$ is doubled?
1. No change
2. $2\times, 4\times$
3. $2\times, 2\times$
4. Not possible to tell

  </div>
  <div>

![](images/pollev.excalidraw.png)

  </div>
</div>

---

<div class='columns'>
  <div>

**Small N**

Two algorithms solve the same problem:

Algorithm A: Runtime = 100n operations
Algorithm B: Runtime = n² operations

For n = 50, which algorithm is faster?
1. A ($100n$)
2. B ($n^2$)
3. Same
4. Not possible to tell

  </div>
  <div>

![](images/pollev.excalidraw.png)

  </div>
</div>

---

<div class='columns'>
  <div>

**Large N**

Two algorithms solve the same problem:

Algorithm A: Runtime = 100n operations
Algorithm B: Runtime = n² operations

For n = 1,000, which algorithm is faster?
1. A ($100n$)
2. B ($n^2$)
3. Same
4. Not possible to tell

  </div>
  <div>

![](images/pollev.excalidraw.png)

  </div>
</div>

---

**Algorithm 1 Big O**

<div class='columns'>
  <div>

```java
public static long mystery(long n) {
    long result = 1;
    for (long i = 1; i <= n; i = i * 2) {
        result = result + i;
    }
    return result;
}
```

What's the runtime order-of-growth?
1. $O(1)$
2. $O(\lg n)$
3. $O(n)$
4. $O(n \lg n)$
5. $O(n^2)$

</div>
  <div>

![](images/pollev.excalidraw.png)

  </div>
</div>

---

**Algorithm 2 Big O**

<div class='columns'>
  <div>

```java
public static long mystery(long n) {
    long result = 1;
    for (long i = 1; i <= n; i = i * 2) {
      result = result + i;
      for (long j = 0; j < i; j++) {
        result = result + j;
    }
    return result;
}
```

What's the runtime order-of-growth?
1. $O(1)$
2. $O(\lg n)$
3. $O(n)$
4. $O(n \lg n)$
5. $O(n^2)$

</div>
  <div>

![](images/pollev.excalidraw.png)

  </div>
</div>

---

**Algorithm 3 Big O**

<div class='columns'>
  <div>

```java
public static long mystery(long n) {
    long result = 1;
    for (long i = 1; i <= n; i = i * 2) {
      result = result + i;
      for (long j = 0; j < n; j++) {
        result = result + j;
    }
    return result;
}
```

What's the runtime order-of-growth?
1. $O(1)$
2. $O(\lg n)$
3. $O(n)$
4. $O(n \lg n)$
5. $O(n^2)$

</div>
  <div>

![](images/pollev.excalidraw.png)

  </div>
</div>

---

## Recursive Runtimes

<div class='columns'>
  <div>

**e.g. factorial (recursive)**

```java
public static long factorial(long n) {
    if (n == 0 || n == 1) {
      return 1;
    }
    return n * factorial(n - 1);
}
```

```math
\boxed{T(n) = T(n - 1) + O(1)}
```

  </div>
  <div>

1. Unroll the recurrence:

```math
\begin{align*}
T(n) &= T(n - 1) + 1 \\
     &= T(n - 2) + 1 + 1 \text { (unroll) } \\
     &= T(n - k) + k \text{ ,where } k \in {1, 2, ..., ?} \\
\end{align*}
```

2. Find max $k$

```math
\begin{align*}
n - k &>= 1 \\
\implies k &<= n - 1
\end{align*}
```

3. Plug in max $k$
  
```math
\begin{align*}
T(n) &= T(n - k) + k  \\
     &= T(1) + n - 1 \\
     &= 1 + n - 1 \\
     &= n
\end{align*}
```

So, $\boxed{T(n) = O(n)}$, same as for the iterative solution.

  </div>
</div>

---

**e.g. divide-and-conquer sort**

$T(n) = \boxed{2 \times T(n/2) + n}$

1. Unroll the recurrence:

```math
\begin{align*}
  T(n) &= 2 T(n/2) + n \\
       &= 4T(n/4) + n + n \\
       &= 8T(n/8) + n + n + n \\
       &= 2^k T(n/2^k) + kn \text{ , where } k \in {1, 2, ..., ?}
\end{align*}
```

2. Find max $k$

```math
\begin{align*}
\frac{n}{2^k} &>= 1 \\
\implies 2^k &<= n \\
\implies k &<= \lg n
\end{align*}
```

3. Plug in max $k$

```math
\begin{align*}
T(n) &= 2^k T(n/2^k) + kn \\
     &= 2^{\lg n} \times T(1) + (\lg n) \times n \\
     &= n + n \lg n \\
     &= \boxed{O(n \lg n)}
\end{align*}
```

---

### Activity

**Find-max (recursive)**

<div class='columns'>
  <div>

```java
int findMax(int[] a, int start, int end) {
    if ((end - start) == 1) {
      return a[start];
    }
    int mid = (end - start) / 2;
    int maxLeft = findMax(start, mid);
    int maxRight = findMax(mid, end);
    if (maxLeft < maxRight) {
      return maxRight;
    }
    return maxLeft
}
```

Runtime recurrence: $\boxed{T(n) = 2T(n/2) + 1}$

What's the runtime order-of-growth?
1. $O(1)$
2. $O(\lg n)$
3. $O(n)$
4. $O(n \lg n)$

</div>
  <div>

![](images/pollev.excalidraw.png)

  </div>
</div>

---

## Common Big Os

Here are the most common order-of-growth classifications:
| $O$           | description  | doubling ratio | example programs          | notes                                     |
| ------------- | ------------ | -------------- | ------------------------- | ----------------------------------------- |
| $O(1)$        | constant     | 1              | print "Hello World"       |                                           |
| $O(\log n)$   | logarithmic  | 1              | binary search             | reduce problem by half: T(n) = T(n/2) + 1 |
| $O(n)$        | linear       | 2              | factorial                 | single loop over $n$                      |
| $O(n \log n)$ | linearithmic | 2              | mergesort                 | divide-and-conquer: T(n) = 2 T(n/2) + n   |
| $O(n^2)$      | quadratic    | 4              | insertion sort            | two nested loops                          |
| $O(n^3)$      | cubic        | 8              | all triples that sum to 0 | three nested loops                        |
| $O(2^n)$      | exponential  | $2^n$          | all subsets of n elements | impractical for large problems!           |

---

![](images/algorithmic_runtimes_loglog_final.png)

---

### Polynomial vs Exponential

A supercomputer can execute ~$10^{18}$ instructions per second (exaflop)

| Algorithm                | O(n)                                                             | n      | Supercomputer Run Time                                           |
| ------------------------ | ---------------------------------------------------------------- | ------ | ---------------------------------------------------------------- |
| Insertion sort           | $n^2$ (polynomial)                                               | $10^9$ | ~1 second                                                        |
| Subsets of n things      | $2^n$ (exponential)                                              | 100    | > 10,000 years                                                   |
| Permutations of n things | $n! \sim \sqrt{2\pi n} \left(\frac{n}{e}\right)^n$ (exponential) | 52     | > $10^{42}$ years > age of the universe ($14 \times 10^9$ years) |

**Bottom line:** Exponential = effectively impossible even for modest inputs

---

### N lg N vs N

Consider $f_1(n) = n, f_2(n) = n \lg n, f_3(n) = n^2$

```math
\frac{f_1(2n)}{f_1(n)} = \frac{2n}{n} = 2
```

```math
\frac{f_2(2n)}{f_2(n)} = \frac{2n \lg (2n)}{n \lg n} = \frac{2n \lg (n) + 2n}{n \lg n} = 2 + \frac{2}{\lg n} \approx 2 \text{ for large n e.g. } 2^{20}
```

```math
\frac{f_3(2n)}{f_3(n)} = \frac{(2n)^2}{n^2} = 4
```

Conclusion: $n \lg n$ is close to linear for large n

---

## Best/Worst/Average Case

<div class='columns'>
  <div>

**Three cases for any algorithm:**

**Best case:** Fastest possible runtime

- Example: Linear search finds element first → O(1)

**Average case:** Expected runtime on random inputs

- Example: Linear search on average → O(n)

```math
\frac{1}{n} (1 + 2 + ... + n) = \frac{1}{n} \times \frac{n(n+1)}{2} = O(n)
```

**Worst case:** Slowest possible runtime

- Example: Linear search finds element last → O(n)

  </div>
  <div>

Which case to use?
- **best**: not very useful
- **avg**: useful for expected performance on different inputs
- **worst**: useful for upper bound on worst performance (how bad can it get)

  </div>
</div>

---

### Activity

**Binary search best case**

<div class='columns'>
  <div>

Which input is the best case for binary search?

1. target is the first item
2. target is the middle item
3. target is the last item
4. target is not in the sorted list

  </div>

![](images/pollev.excalidraw.png)

</div>

---

**Binary search best case runtime**

<div class='columns'>
  <div>

What is the best case runtime for binary search?

1. $O(1)$
2. $O(\lg n)$
3. $O(n)$
4. $O(n \lg n)$

  </div>

![](images/pollev.excalidraw.png)

</div>

---

**Binary search worst case**

<div class='columns'>
  <div>

Which input is the worst case for binary search?

1. target is the first item
2. target is the middle item
3. target is the last item
4. target is not in the sorted list

  </div>

![](images/pollev.excalidraw.png)

</div>

---

**Binary search worst case runtime**

<div class='columns'>
  <div>

What is the worst case runtime for binary search?

1. $O(1)$
2. $O(\lg n)$
3. $O(n)$
4. $O(n \lg n)$

  </div>

![](images/pollev.excalidraw.png)

</div>

---

**Binary search average case runtime**

<div class='columns'>
  <div>

What is the average case runtime for binary search?

1. $O(1)$
2. $O(\lg n)$
3. $O(n)$
4. $O(n \lg n)$

  </div>

![](images/pollev.excalidraw.png)

</div>

---

## Amortized Cost

> The average cost per operation over a sequence of operations, even when individual operations have different costs

Illustration: dynamic array
- Start with capacity 1
- When full, double the capacity and copy

Sequence of insertions:

| Operation | Size | Capacity | Cost | Why?                    |
| --------- | ---- | -------- | ---- | ----------------------- |
| 1         | 1    | 1        | 1    | insert into empty array |
| 2         | 2    | 2        | 2    | double                  |
| 3         | 3    | 4        | 3    | double                  |
| 4         | 4    | 4        | 1    | space available         |
| 5         | 5    | 8        | 5    | double                  |
| 6         | 6    | 8        | 1    | space available         |
| 7         | 7    | 8        | 1    | space available         |
| 8         | 8    | 8        | 1    | space available         |

<div class='columns'>
  <div>

Analysis for 8 insertions:

- Worst-case cost of one insertion = O(n)
- Total cost of 8 insertions = 15
- Amortized cost over 8 insertions = $\frac{15}{8} = 1.875$

  </div>
  <div>

Analysis for $2^k$ insertions: 

- The resizes will happen on insertion numbers $2, 3, 5, 9, ..., (2^{k-1} + 1)$
- The number of copies will be $1, 2, 4, ..., 2^{k-1}$
- So the total number of copies = $1 + 2 + 4 + ... + 2^{k-1} = 2^k - 1$
- So the amortized cost of copies = $\frac{2^k - 1}{2^k} = O(1)$

  </div>
</div>

---

### Activity

**Dynamic array with additive increase**

<div class='columns'>
  <div>

Suppose you implement a dynamic array with a +3 growth strategy i.e. when the array is out of space on an insertion, add 3 to the capacity.

| Operation | Size | Capacity | Cost | Why?                    |
| --------- | ---- | -------- | ---- | ----------------------- |
| 1         | 1    | 1        | 1    | insert into empty array |
| 2         | 2    | 4        | 2    | +3                      |
| 3         | 3    | 4        | 1    | space available         |
| 4         | 4    | 4        | 1    | space available         |
| 5         | 5    | 7        | 5    | +3                      |
| 6         | 6    | 7        | 1    | space available         |
| 7         | 7    | 7        | 1    | space available         |
| 8         | 8    | 10       | 8    | +3                      |

- Total copies after $n = (3k+2)$ insertions is $1 + 4 + 7 + ... + (3k+1) = 3k(k+1)/2 + k + 1 = O(k^2)$

What is the amortized cost of an insertion?

1. $O(1)$
2. $O(\lg n)$
3. $O(n)$
4. $O(n \lg n)$

  </div>

![](images/pollev.excalidraw.png)

</div>

---
