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

# Bits

---
layout: two-cols-header
---

## Data Representation

::left::

- All data types are represented as bits

Java:

<Transform :scale="0.7">

| Type | Bits | Range |
|------|------|-------|
| `byte` | 8 | -128 to 127 |
| `short` | 16 | -32,768 to 32,767 |
| `int` | 32 | $-2^{31}$ to $2^{31}-1$ |
| `long` | 64 | $-2^{63}$ to $2^{63}-1$ |
| `float` | 32 | IEEE 754 |
| `double` | 64 | IEEE 754 |
| `char` | 16 | 0 to 65,535 (unsigned) |
| `boolean` | JVM-defined | `true`/`false` |

</Transform>


::right::

- 32-bit `float`:

  ```
  [1 sign][8 exponent][23 mantissa]
  31      30-23       22-0
  ```

  $(-1)^{\text{sign}} \times 1.\text{mantissa} \times 2^{\text{exp} - 127}$

  - `1.` is implicit (hidden bit)
  - Exponent biased by 127

- Integers use **two's complement**:
  - negate: flip all bits, add 1
  - MSB has place value $-2^{31}$ (for a 32-bit int)

  e.g. `-3` as an 8-bit int:

  <Transform :scale=0.7>

  ```
  3  =  0000 0011
  ~3  =  1111 1100   (flip)
  -3  =  1111 1101   (+1)
  ```
  </Transform>

---

## Bitwise Operators

| Operator | Java | Example | Result |
|----------|------|---------|--------|
| AND | `a & b` | `5 & 3` | $0101_2 \land 0011_2 = 0001_2 = 1$ |
| OR | `a \| b` | `5 \| 3` | $0101_2 \lor 0011_2 = 0111_2 = 7$ |
| XOR | `a ^ b` | `5 ^ 3` | $0101_2 \oplus 0011_2 = 0110_2 = 6$ |
| NOT | `~a` | `~5` | $\lnot 0101_2 = 1010_2 = 10$ |
| Left shift | `a << n` | `1 << 3` | $0001_2 \ll 3 = 1000_2 = 8$ |
| Right shift (signed) | `a >> n` | `-8 >> 1` | $1000_2 \gg 1 = 1100 = -4$ |
| Right shift (unsigned) | `a >>> n` | `-8 >>> 1` | $1000_2 \ggg 1 = 0100 = 4$ |


---
layout: two-cols-header
---

## Bit Masks

> Bitmask = integer used to select, set, clear, or toggle specific bits in another integer via bitwise operators

::left::

Example:
- value = 1010
- mask = 0011 (targets the lower 2 bits)

<Transform :scale="0.7">

| Pattern | Java | Example Result |
|---------|------|------------------------|
| Select masked bits | `value & mask` | 0010 |
| Set masked bits | `value \| mask` | 1011 |
| Clear masked bits | `value & ~mask` | 1000 |
| Toggle masked bits | `value ^ mask` | 1001 |


</Transform>


::right::

Common masks
- `1 << i` (single bit i)
- `(1 << i) - 1` (lower i bits)
- `0xFF` (lower 8 bits)
- `0xFFFF` (lower 16 bits)

---

## Common Problems

- Bit arrays
  - e.g. sort a set of 10-digit phone numbers
    - Create an int[] of size $10^{10} / 32$ 
    - Set the ith bit if the ith integer is in the set
- Enumerate all subsets of a set of n items
  - Iterate over all n-bit strings
    - Each 1 means that item is selected in the subset 