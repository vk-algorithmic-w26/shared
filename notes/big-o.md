# [CSD436:](./index.md) Performance Analysis ("Big O")

- [CSD436: Performance Analysis ("Big O")](#csd436-performance-analysis-big-o)
  - [Case Study](#case-study)
  - [Example: Factorial](#example-factorial)
  - [Order-of-growth Classifications](#order-of-growth-classifications)
  - [Polynomial vs Exponential](#polynomial-vs-exponential)
  - [N lg N](#n-lg-n)
  - [Best/Worst/Average Case](#bestworstaverage-case)
  - [Recurrence Calculations](#recurrence-calculations)
  - [Amortized Cost](#amortized-cost)


## Case Study

Q. Sort a list of integers between 0 (inclusive) and 1000 (exclusive).

  `[..., 42, 6, 901, ...] => [..., 6, ..., 42, ..., 901, ...]`

Possible solutions:

1. Use a *permutator* i.e. for each permutation of the list, if it's sorted then return it, otherwise continue
2. Use a *compare-and-swap* algorithm like insertion sort
3. Use a *divide-and-conquer* algorithm like quicksort or mergesort
4. Use a *counting array* i.e. for each integer $i$ increment the count at index $i$

Which of the above solutions are reasonable? Which are optimal? Which one will you choose and why?

---

**Measure Runtimes**

- Implement each solution in a program like [Sorter.java](/code/java/Sorter.java)
- Measure runtimes for different list sizes

|          N | Permutator |    CAS |    DAQ | Counting |
| ---------: | ---------: | -----: | -----: | -------: |
|         10 |        1 s |      0 |      0 |        0 |
|        100 |          - |      0 |      0 |        0 |
|      1,000 |          - |   7 ms |      0 |        0 |
|     10,000 |          - | 148 ms |   2 ms |     1 ms |
|    100,000 |          - |  9.4 s |  14 ms |     3 ms |
|  1,000,000 |          - |      - | 106 ms |     9 ms |
| 10,000,000 |          - |      - | 786 ms |    54 ms |


So looks like **counting sort** is the winner.

And **permutation sort** is useless (it can't even sort a 100 items)

---

**Analyze Algorithms**

- But we want to know which solution to build before we build it!
- Calculate the runtime of each algorithm? Not feasible
- But can calculate the *order of growth* of the runtime as a *function of the problem size*
- It denotes *how the runtime increase when the problem size increases* (with a few caveats)
- It is expressed using the **"Big O" notation** $O(f(n))$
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

**Activity: Coefficient Confusion**

A student claims: "Algorithm X takes 100n² operations and Algorithm Y takes n³ operations. For n=50, Algorithm X does 250,000 operations but Algorithm Y only does 125,000 operations. Therefore Algorithm X has worse Big O complexity."

Is the student correct? Why or why not?

---

## Example: Factorial

```java
public static long factorial(long n) {
    long result = 1;
    for (long i = 1; i <= n; i++) {
        result = result * i;
    }
    return result;
}
```

Somewhat precise runtime:
- $1 + n \times 2 + 1 = 2n + 2$
  
Keeping only the leading term with coefficient 1, the runtime becomes:
- $O(n)$

What does this mean?
- When $n$ doubles, the runtime is expected to double as well (at least for large values of n)

---

**Verify Growth**

Results from measurements:


| n     | seconds | measured-ratio | O-ratio |
| ----- | ------- | -------------- | ------- |
| 100   | 0.01    |                |         |
| 200   | 0.01    | 2.20           | 2.0     |
| 400   | 0.02    | 2.18           | 2.0     |
| 800   | 0.05    | 2.17           | 2.0     |
| 1600  | 0.11    | 2.06           | 2.0     |
| 3200  | 0.22    | 2.07           | 2.0     |
| 6400  | 0.44    | 1.96           | 2.0     |
| 12800 | 0.87    | 2.00           | 2.0     |
| 25600 | 1.75    | 2.00           | 2.0     |

---

**Activity: Algorithm Race Prediction**

Problem: find the maximum value in an unsorted array of n integers

Possible solutions:
1. *Iterate* over the values, updating the max-value seen so far along the way
2. *Sort* the values and then return the last value
3. *Recursively* find the max in the left half and the right half and return the max of the two

What's the Big O runtime of each solution?

Which one will you choose in an interview?

---

## Order-of-growth Classifications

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

## Polynomial vs Exponential

A supercomputer can execute ~$10^{18}$ instructions per second (exaflop)

| Algorithm                | O(n)                                                             | n      | Supercomputer Run Time                                           |
| ------------------------ | ---------------------------------------------------------------- | ------ | ---------------------------------------------------------------- |
| Insertion sort           | $n^2$ (polynomial)                                               | $10^9$ | ~1 second                                                        |
| Subsets of n things      | $2^n$ (exponential)                                              | 100    | > 10,000 years                                                   |
| Permutations of n things | $n! \sim \sqrt{2\pi n} \left(\frac{n}{e}\right)^n$ (exponential) | 52     | > $10^{42}$ years > age of the universe ($14 \times 10^9$ years) |

**Bottom line:** Exponential = effectively impossible even for modest inputs

---

## N lg N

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

**Three cases for any algorithm:**

**Best case:** Fastest possible runtime

- Example: Linear search finds element first → O(1)

**Average case:** Expected runtime on random inputs

- Example: Linear search on average → O(n/2) = O(n)

**Worst case:** Slowest possible runtime

- Example: Linear search finds element last → O(n)

---

**Activity: Nested Loop Race**

<div class='columns'>
  <div>

```java
// Snippet A
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        sum += i * j;
    }
}
```

  </div>
  <div>
   
```java
// Snippet B
for (int i = 0; i < n; i++) {
    for (int j = i; j < n; j++) {
        sum += i * j;
    }
}
```

  </div>
  <div>
   
```java
// Snippet C
for (int i = 0; i < n; i++) {
    for (int j = 0; j < i; j++) {
        sum += i * j;
    }
}
```

  </div>
</div>

What's the Big O runtime of each snippet?

---

## Recurrence Calculations

Example: $T(n) = \boxed{2 \times T(n/2) + n}$

Unroll the recurrence:

```math
\begin{align*}
  T(n) &= 2 T(n/2) + n \\
       &= 4T(n/4) + n + n \\
       &= 8T(n/8) + n + n + n \\
       &= 2^k T(n/2^k) + kn
\end{align*}
```

Calculate k:

```math
\frac{n}{2^k} = 1
\implies k = \lg n             
```

So,

```math
T(n) = 2^{\lg n} T(1) + n \lg n = 2 + n \lg n = \boxed{O(n \lg n)}
```

---

**Another One**

Example: $T(n) = \boxed{2 \times T(n/2) + 1}$

Unroll the recurrence:

```math
\begin{align*}
  T(n) &= 2 T(n/2) + 1 \\
       &= 4T(n/4) + 2 + 1 \\
       &= 8T(n/8) + 4 + 2 + 1 \\
       &= 2^k T(n/2^k) + 2^k - 1
\end{align*}
```

Calculate k:

```math
\frac{n}{2^k} = 1
\implies k = \lg n             
```

So,

```math
T(n) = 2^{\lg n} T(1) + 2^{\lg n} - 1 = n + n - 1 = 2n - 1 = \boxed{O(n)}
```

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

- Worst-case cost of one insertion = O(n)
- Total cost of 8 insertions = 15
- Amortized cost over 8 insertions = $\frac{15}{8} = O(1)$

---