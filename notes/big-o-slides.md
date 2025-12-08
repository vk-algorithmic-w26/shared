---
marp: true
theme: default
paginate: true
header: 'Performance Analysis (Big O) &nbsp;&nbsp;|&nbsp;&nbsp; Algorithmic Problem Solving &nbsp;&nbsp;|&nbsp;&nbsp; Winter 2026 &nbsp;&nbsp;|&nbsp;&nbsp; Vishesh Khemani'
---

# Performance Analysis ("Big O")

---

# Why Performance Matters

**Two critical costs of any program:**

1. **Time** - How long does it take to run?
2. **Memory** - How much memory does it use?

**Reality check:**
A program that is much slower than required or uses more memory than available is **useless**

---

# Two Analysis Strategies

**A posteriori (after the fact):**
- Run the program and measure the cost
- Real-world performance data
- System-dependent results

**A priori (before the fact):**
- Analyze the program to determine cost
- No execution needed
- Predict performance

**Which should you use?** Both!

---

# The Analysis Workflow

**Before coding:**
- Analyze the cost of proposed algorithms
- Determine if they meet performance requirements
- Choose the most efficient approach

**After coding:**
- Measure actual runtime
- Verify it meets requirements
- Identify bottlenecks

*Today we focus on the "before" part*

---

# Section 1: Runtime Analysis Fundamentals

---

# Donald Knuth's Framework

**Donald Knuth:** Turing Award winner, father of algorithm analysis

**Total runtime depends on two factors:**

1. **Cost of executing each statement**
   - Property of the system (language + hardware)
   
2. **Frequency of executing each statement**
   - Property of the algorithm (language/hardware independent)

**Formula:** Total runtime = $\sum c_i f_i$

---

# The Problem with Exact Analysis

**Precise calculation:** $\sum c_i f_i$

**Why this is tedious:**
- Must count every statement execution
- Coefficients vary by system
- Too detailed for practical comparison

**Better approach:** Order of growth analysis
- Simpler yet powerful
- Focuses on what matters most
- System-independent comparison

---

# Problem Size

**Most programs have a problem size** that characterizes difficulty

**Examples:**
- Computing $n!$ → problem size is $n$
- Sorting an array → problem size is array length
- Searching a tree → problem size is number of nodes

**Key insight:** As problem size increases, runtime increases

*How fast does runtime grow with problem size?*

---

# Order of Growth

**Definition:** How runtime increases when problem size increases

**Expressed using "Big O" notation:** $O(f(n))$
- $n$ is the problem size
- $f(n)$ is a function describing growth rate

**Example:** 
- If doubling $n$ doubles the runtime → $O(n)$ (linear)
- If doubling $n$ quadruples the runtime → $O(n^2)$ (quadratic)

---

# Simplification Rules

**Big O uses two key simplifications:**

**Rule 1: Keep only the leading term**
- $n^2 + 2n + 3 \rightarrow n^2$
- Higher powers dominate for large $n$

**Rule 2: Set coefficient to 1**
- $6n^2 \rightarrow n^2$
- Constants don't affect growth rate

**Why simplify?** Focus on scalability, not system details

---

# 📊 Quick Poll

**What is the Big O of:** $5n^3 + 100n^2 + 1000n + 50$

A) $O(5n^3)$
B) $O(n^3)$
C) $O(100n^2)$
D) $O(n)$

---

# What Big O Tells Us

**Big O specifies the ratio of runtimes:**

$$\frac{\text{runtime}(n_2)}{\text{runtime}(n_1)} = \frac{f(n_2)}{f(n_1)}$$

**For large $n_1$ and $n_2$**

**Example with $O(n^2)$:**
- If you double $n$: runtime increases by factor of 4
- If you triple $n$: runtime increases by factor of 9

**What about small $n$?** Already fast, so we don't worry about it!

---

# Section 2: Factorial Example

Seeing Big O analysis in action

---

# Factorial Algorithm

```java
public static long factorial(long n) {
    long result = 1;
    for (long i = 1; i <= n; i++) {
        result = result * i;
    }
    return result;
}
```

**Let's analyze the runtime...**

---

# Counting Operations

```java
public static long factorial(long n) {
    long result = 1;              // 1 operation
    for (long i = 1; i <= n; i++) { // loop runs n times
        result = result * i;      // 2 operations per iteration
    }
    return result;                // 1 operation
}
```

**Precise count:** $1 + n \times 2 + 1 = 2n + 2$

**Big O simplification:** $O(n)$

---

# Empirical Validation

Running the factorial code with different values of $n$:

| n     | seconds | measured ratio | O(n) predicts |
|-------|---------|----------------|---------------|
| 100   | 0.01    | -              | -             |
| 200   | 0.01    | 2.20           | 2.0           |
| 400   | 0.02    | 2.18           | 2.0           |
| 800   | 0.05    | 2.17           | 2.0           |
| 1600  | 0.11    | 2.06           | 2.0           |
| 3200  | 0.22    | 2.07           | 2.0           |

**Observation:** Measured ratios approach 2.0 for larger $n$!

---

# Empirical Validation (cont.)

| n     | seconds | measured ratio | O(n) predicts |
|-------|---------|----------------|---------------|
| 6400  | 0.44    | 1.96           | 2.0           |
| 12800 | 0.87    | 2.00           | 2.0           |
| 25600 | 1.75    | 2.00           | 2.0           |
| 51200 | 3.50    | 2.01           | 2.0           |

**Conclusion:** Theory matches reality! Big O works.

---

# 💡 Application Exercise

**Problem:** Analyze this function's Big O complexity

```java
public static int sum(int[] array) {
    int total = 0;
    for (int i = 0; i < array.length; i++) {
        total += array[i];
    }
    return total;
}
```

---

# Section 3: Common Growth Classifications

Understanding the landscape of algorithmic complexity

---

# The Big O Hierarchy

| Big O | Description | Doubling Ratio | Example |
|-------|-------------|----------------|---------|
| $O(1)$ | constant | 1 | array access |
| $O(\log n)$ | logarithmic | 1 | binary search |
| $O(n)$ | linear | 2 | factorial |
| $O(n \log n)$ | linearithmic | ~2 | mergesort |
| $O(n^2)$ | quadratic | 4 | insertion sort |
| $O(n^3)$ | cubic | 8 | triple sum |
| $O(2^n)$ | exponential | $2^n$ | all subsets |

---

# Constant Time: O(1)

**Definition:** Runtime doesn't depend on input size

**Examples:**
- Print "Hello World"
- Access array element: `array[5]`
- Simple arithmetic: `x + y`

**Doubling ratio:** 1 (no change in runtime)

**Key insight:** Same speed regardless of $n$

---

# Logarithmic Time: O(log n)

**Definition:** Reduce problem size by constant factor each step

**Classic example:** Binary search
- Each comparison eliminates half the search space
- Recurrence: $T(n) = T(n/2) + 1$

**Doubling ratio:** $\approx 1$ (barely grows!)

**Why it's fast:** $\log_2(1,000,000) \approx 20$ operations

---

# Linear Time: O(n)

**Definition:** Single pass through input

**Examples:**
- Finding maximum in array
- Factorial computation
- Linear search

**Doubling ratio:** 2
- Double the input → double the time

**Common pattern:** One loop over $n$ elements

---

# Linearithmic Time: O(n log n)

**Definition:** Divide-and-conquer algorithms

**Classic example:** Mergesort
- Divide array in half recursively: $\log n$ levels
- Merge takes $O(n)$ at each level
- Recurrence: $T(n) = 2T(n/2) + n$

**Doubling ratio:** ~2 (close to linear for large $n$)

**Key insight:** Best possible comparison-based sorting!

---

# Understanding N log N

**Is $n \log n$ closer to linear or quadratic?**

Compare doubling ratios:
- $f_1(n) = n$: ratio = $\frac{2n}{n} = 2$
- $f_2(n) = n \log n$: ratio = $\frac{2n \log(2n)}{n \log n} = 2 + \frac{2}{\log n} \approx 2$
- $f_3(n) = n^2$: ratio = $\frac{4n^2}{n^2} = 4$

**Conclusion:** $n \log n$ is much closer to linear than quadratic!

---

# Quadratic Time: O(n²)

**Definition:** Two nested loops over input

**Example pattern:**
```java
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++) {
        // constant work here
    }
}
```

**Doubling ratio:** 4
- Double the input → 4x the time

**Common in:** Nested iteration, pairwise comparisons

---

# Cubic Time: O(n³)

**Definition:** Three nested loops

**Example:** Finding triples that sum to zero

**Doubling ratio:** 8
- Double the input → 8x the time

**Reality check:** Becomes impractical quickly
- $n = 1000 \rightarrow 10^9$ operations

---

# Exponential Time: O(2ⁿ)

**Definition:** Runtime doubles with each increment of $n$

**Examples:**
- Generate all subsets of $n$ elements
- Traveling salesman
- Recursive Fibonacci (naive)

**Doubling ratio:** $2^n$ (catastrophic!)

**Bottom line:** Effectively impossible for modest $n$ (> 30)

---

# Visualizing Growth Rates

![width:800px](images/runtime_complexity_zoomed.png)

*For smaller values of n, all complexities except exponential are reasonable*

---

# Visualizing Growth Rates (cont.)

![width:900px](images/runtime_complexity_true_exponential.png)

*Notice how exponential growth dominates everything else*

---

# Section 4: Polynomial vs Exponential

The great divide in computational complexity

---

# The Supercomputer Test

**Modern supercomputer:** ~$10^{18}$ operations/second (exaflop)

| Algorithm | Big O | n | Runtime |
|-----------|-------|---|---------|
| Insertion sort | $n^2$ | $10^9$ | ~1 second |
| All subsets | $2^n$ | 100 | > 10,000 years |
| All permutations | $n!$ | 52 | > $10^{42}$ years |

**Universe age:** ~$14 \times 10^9$ years

**Conclusion:** Exponential = effectively impossible

---

# 📊 Quick Poll

**Your algorithm has O(2ⁿ) complexity. What's the largest input size you can reasonably handle?**

A) n = 100
B) n = 1,000
C) n = 10,000
D) n = 30

---

# Section 5: Best, Worst, and Average Cases

Different ways to measure algorithm performance

---

# Three Types of Analysis

**Best case:** Fastest possible runtime
- Optimistic scenario
- Example: Linear search finds element immediately → $O(1)$

**Worst case:** Slowest possible runtime
- Pessimistic scenario
- Example: Linear search element is last → $O(n)$

**Average case:** Expected runtime on random inputs
- Realistic scenario
- Example: Linear search on average → $O(n/2) = O(n)$

---

# Which Case Matters Most?

**For complexity theory: Focus on worst case**

**Why?**
- Provides guarantees (no nasty surprises)
- Simplifies analysis (one number to track)
- Matters for critical systems (no unbounded delays)

**When is average case useful?**
- Understanding typical performance
- Amortized analysis
- Practical optimization decisions

---

# Section 6: Practice Exercises

Applying Big O analysis to real code

---

# Exercise 1: Linear Search

```java
public static boolean contains(int[] a, int target) {
    if (a.length < 1) {
        return false;
    }
    for (int i = 0; i < a.length; i++) {
        if (a[i] == target) {
            return true;
        }
    }
    return false;
}
```

**What is the Big O runtime?**

---

**Exercise 1: Solution**

```java
public static boolean contains(int[] a, int target) {
    if (a.length < 1) {     // O(1)
        return false;
    }
    for (int i = 0; i < a.length; i++) {  // runs n times
        if (a[i] == target) {  // O(1) per iteration
            return true;
        }
    }
    return false;
}
```

**Answer:** $O(n)$ where $n$ is array length
- Best case: $O(1)$ (found immediately)
- Worst case: $O(n)$ (found last or not at all)
- Average case: $O(n/2) = O(n)$

---

# Exercise 2: Pairs Sum

```java
public static void printPairsThatSumToZero(int[] a) {
    for (int i = 0; i < a.length; i++) {
        for (int j = i + 1; j < a.length; j++) {
            if ((a[i] + a[j]) == 0) {
                System.out.println(a[i] + " + " + a[j] + " = 0");
            }
        }
    }
}
```

**What is the Big O runtime?**

---

# Exercise 2: Solution

**Counting inner loop executions:**
- When $i = 0$: runs $n-1$ times
- When $i = 1$: runs $n-2$ times
- When $i = 2$: runs $n-3$ times
- ...
- When $i = n-2$: runs $1$ time

**Total:** $(n-1) + (n-2) + ... + 1 = \frac{n(n-1)}{2}$

**Simplify:** $\frac{n^2 - n}{2} \rightarrow n^2$

**Answer:** $O(n^2)$

---

# 💡 Application Exercise

**Problem:** What is the Big O of this code?

```java
public static void printTriplesThatSumToZero(int[] a) {
    for (int i = 0; i < a.length; i++) {
        for (int j = i + 1; j < a.length; j++) {
            int sum = a[i] + a[j];
            for (int k = j + 1; k < a.length; k++) {
                if ((sum + a[k]) == 0) {
                    System.out.println(a[i] + " + " + 
                        a[j] + " + " + a[k] + " = 0");
                }
            }
        }
    }
}
```

---

# Exercise 3: Solution

**Three nested loops → $O(n^3)$**

**Detailed counting:**
- Outer loop: $n$ iterations
- Middle loop: varies from $n-1$ to $1$
- Inner loop: varies based on $j$

**Mathematical sum:**
$$\sum_{i=1}^{n-2} \sum_{j=i+1}^{n-1} (n - j) \rightarrow n^3$$

**Pattern recognition:** Three nested loops → cubic complexity

---

# Common Complexity Patterns

**Quick recognition guide:**

| Pattern | Complexity |
|---------|------------|
| Single loop | $O(n)$ |
| Two nested loops | $O(n^2)$ |
| Three nested loops | $O(n^3)$ |
| Divide by 2 each iteration | $O(\log n)$ |
| Divide and conquer | $O(n \log n)$ |
| Try all subsets | $O(2^n)$ |
| Try all permutations | $O(n!)$ |

---

# Key Takeaways

**Big O fundamentals:**
- Measures how runtime scales with input size
- Simplify by keeping leading term with coefficient 1
- Focus on large $n$ behavior

**Common complexities:**
- Polynomial ($O(1), O(\lg n), O(n), O(n \lg n), O(n^2), O(n^3)$) → practical
- Exponential ($O(2^n), O(n!)$) → impractical for large $n$

---

# Key Takeaways (cont.)

**Practical wisdom:**
- Analyze before coding
- Measure after coding
- Worst case provides guarantees
- $O(\lg n)$ is close to constant for large $n$
- $O(n \log n)$ is close to linear for large $n$
- Exponential growth is the computational barrier

