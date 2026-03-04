---
theme: neversink
neversink_slug: 'Vishesh Khemani'
addons:
  - slidev-component-poll
pollSettings:
  anonymous: true
drawings:
  presenterOnly: true
  syncAll: false
---

# Useful Math

---
layout: two-cols-header
---

## Sum 1 + 2 + ... + N

::left::

Why useful?
- Shows up in computing run times for nested loops

  Example:

  ```java
  for (int i = 1; <= n; i++) {
    for (int j = 0; j < i; j++) {
      ...
    }
  }
  ```

  The body of the inner loop runs $1 + 2 + ... + n$ times

::right::

$$
\begin{align*} \\
S &= 1 + 2 + ... + (n - 1) + n \\
\text{Case} &: \text{n even} \\
S  &= \underbrace{(1 + n) + (1 + n) + ...}_{n/2} \\
  &= \boxed{\frac{n(n+1)}{2}} \\
\text{Case} &: \text{n odd} \\
S  &= \underbrace{(1 + n) + (1 + n) + ...}_{(n - 1)/2}  + (n+1) /2 \\
  &= \frac{(n-1)(n+1) + (n+1)}{2} \\
  &= \boxed{\frac{n(n+1)}{2}} \\
\end{align*}
$$

---
layout: two-cols-header
---

## Sum 1 + 2 + 4 + 8 + ...

::left::

Why useful?
- Shows up in binary trees

  Example: a complete binary tree of height $h$ has how many nodes?

  $2^0 + 2^1 + 2^2 + ... + 2^h$

::right::

Method 1:
$$
\begin{align*} \\
S &= 2^0 + 2^1 + ... + 2^n \\
\implies 2S &= \hspace{0.7cm} 2^1 + ... + 2^n + 2^{n+1} \\
\implies 2S - S &= 2^{n+1} - 1 \\
\implies S &= \boxed{2^{n+1} - 1} \\
\end{align*}
$$

Method 2:
$$
\begin{align*}
  & \overbrace{001}^{n+1} \\
+ & 010 \\
+ & \underline{100} \\
  & 111 = \boxed{2^{n+1} - 1}
\end{align*}
$$

---
layout: two-cols-header
---

## Permutations

::left::

How many ways of arranging $n$ unique items?

- $n$ slots
- First slot can be filled $n$ ways
  - Then second slot can be filled $(n-1)$ ways
    - And so on until the nth slot
- So $n(n-1)(n-2)...1 = \boxed{n!}$

::right::

How many ways of arranging $k$ items from $n$ unique items?

- $n$ slots
- First slot can be filled $n$ ways
  - Then second slot can be filled $(n-1)$ ways
    - And so on until the kth slot
- So $n(n-1)(n-2)...(n-k+1) = \boxed{\frac{n!}{(n-k)!}}$

---
layout: two-cols-header
---

## Combinations

::left::

How many ways of selecting $k$ items from $n$ unique items, where the ordering of the $k$ items doesn't matter?

- We've seen that there are $\frac{n!}{(n-k)!}$ ways of arranging $k$ items chosen from $n$ unique items
- Each $k$ subset has $k!$ ways of arranging
- If we don't care about arrangement, divide the above result by $k!$
- So, number of selections = $\binom{n}{k} = \boxed{\frac{n!}{k!(n-k)!}}$

---

## Exponents

Key rules ($a, b \neq 0$):

$$
\begin{align*}
a^m \cdot a^n &= a^{m+n} &&\quad a^0 = 1 \\
\frac{a^m}{a^n} &= a^{m-n} &&\quad a^{-n} = \frac{1}{a^n} \\
(a^m)^n &= a^{mn} &&\quad a^{1/n} = \sqrt[n]{a} \\
(ab)^n &= a^n b^n
\end{align*}
$$

Why useful?
- Counting subsets: a set of $n$ items has $2^n$ subsets
- Powers of 2 appear everywhere in CS: $2^{10} \approx 10^3$, so $2^{10k} \approx 10^{3k}$

---
layout: two-cols-header
---

## Logarithms

::left::

$\log_b(x) = y \iff b^y = x$

In CS, $\log$ usually means $\log_2$.

Key rules:

$$
\begin{align*}
\log(xy) &= \log x + \log y \\
\log\!\left(\frac{x}{y}\right) &= \log x - \log y \\
\log(x^k) &= k\log x \\
\log_b(x) &= \frac{\log x}{\log b} \quad \text{(change of base)}
\end{align*}
$$

::right::

Why useful?
- $\log_2 n$ = number of times you can halve $n$ before reaching 1
  - Binary search, BST search, etc. are all $O(\log n)$
- $\log_2 n$ = number of bits needed to represent $n$
- $\log$ and exponent are inverses: $2^{\log_2 n} = n$

Key values to know:

<Transform :scale=0.7>

| $n$ | $\log_2 n$ |
|-----|-----------|
| $2^{10} = 1024$ | $10$ |
| $2^{20} \approx 10^6$ | $20$ |
| $2^{30} \approx 10^9$ | $30$ |

</Transform>

