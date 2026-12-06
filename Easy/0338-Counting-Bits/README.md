# 338. Counting Bits

## Problem Statement

Given an integer `n`, return an array `ans` of length `n + 1` such that for each `i` (`0 <= i <= n`), `ans[i]` is the number of `1`'s in the binary representation of `i`.

**Example 1:**

```text
Input: n = 2
Output: [0,1,1]

Explanation:
0 = 0    → 0 set bits
1 = 1    → 1 set bit
2 = 10   → 1 set bit
```

**Example 2:**

```text
Input: n = 5
Output: [0,1,1,2,1,2]

Explanation:
0 = 0     → 0 set bits
1 = 1     → 1 set bit
2 = 10    → 1 set bit
3 = 11    → 2 set bits
4 = 100   → 1 set bit
5 = 101   → 2 set bits
```

## Java Solution

```java
class Solution {
    public int[] countBits(int n) {

        int[] ans = new int[n + 1];

        for (int i = 1; i <= n; i++) {

            if (i % 2 == 0) {
                ans[i] = ans[i / 2];
            } else {
                ans[i] = ans[i / 2] + 1;
            }
        }

        return ans;
    }
}
```

## Approach: Dynamic Programming (Bottom-Up)

We use **Dynamic Programming (DP)** to calculate the number of set bits (1's) in the binary representation of every number from `0` to `n`.

Instead of counting the bits of every number separately, we use previously calculated results.

### Key Observation

There are two cases:

**1. When the number is Even**

If `i` is even, its last binary bit is always `0`.

Removing the last bit is equivalent to dividing the number by 2.

Therefore:

```java
ans[i] = ans[i / 2];
```

Example:

```text
i = 4

Binary: 100
i / 2 = 2

Binary: 10

ans[4] = ans[2] = 1
```

**2. When the number is Odd**

If `i` is odd, its last binary bit is always `1`.

Therefore, we remove the last bit by dividing by 2 and add 1 to the result.

```java
ans[i] = ans[i / 2] + 1;
```

Example:

```text
i = 5

Binary: 101
i / 2 = 2

Binary: 10

ans[5] = ans[2] + 1
       = 1 + 1
       = 2
```

## Algorithm

1. Create an integer array `ans` of size `n + 1`.
2. Initially, `ans[0] = 0` because binary representation of 0 contains no set bits.
3. Run a loop from `i = 1` to `i = n`.
4. Check whether `i` is even or odd.
5. If `i` is even, assign `ans[i] = ans[i / 2]`.
6. If `i` is odd, assign `ans[i] = ans[i / 2] + 1`.
7. Return the `ans` array.

## Step-by-Step Dry Run

Let's understand the execution with:

```text
Input: n = 5
```

Initially:

```text
ans = [0, 0, 0, 0, 0, 0]
```

**Iteration 1: i = 1**

```text
1 is Odd

ans[1] = ans[1 / 2] + 1
       = ans[0] + 1
       = 0 + 1
       = 1

ans = [0, 1, 0, 0, 0, 0]
```

**Iteration 2: i = 2**

```text
2 is Even

ans[2] = ans[2 / 2]
       = ans[1]
       = 1

ans = [0, 1, 1, 0, 0, 0]
```

**Iteration 3: i = 3**

```text
3 is Odd

ans[3] = ans[3 / 2] + 1
       = ans[1] + 1
       = 1 + 1
       = 2

ans = [0, 1, 1, 2, 0, 0]
```

**Iteration 4: i = 4**

```text
4 is Even

ans[4] = ans[4 / 2]
       = ans[2]
       = 1

ans = [0, 1, 1, 2, 1, 0]
```

**Iteration 5: i = 5**

```text
5 is Odd

ans[5] = ans[5 / 2] + 1
       = ans[2] + 1
       = 1 + 1
       = 2

ans = [0, 1, 1, 2, 1, 2]
```

### Dry Run Table

| i | Binary | Condition | Calculation | ans[i] |
|---|---|---|---|---|
| 0 | 0 | Base Case | 0 | 0 |
| 1 | 1 | Odd | ans[0] + 1 | 1 |
| 2 | 10 | Even | ans[1] | 1 |
| 3 | 11 | Odd | ans[1] + 1 | 2 |
| 4 | 100 | Even | ans[2] | 1 |
| 5 | 101 | Odd | ans[2] + 1 | 2 |

**Final Output:**

```text
[0, 1, 1, 2, 1, 2]
```

## Algorithm Pattern Used

**Dynamic Programming (Bottom-Up / Tabulation)**

Why did we use DP?

- Each answer depends on a previously calculated smaller subproblem.
- We avoid recalculating the number of set bits.
- We store previously calculated results in the `ans` array.
- We calculate answers iteratively using a single loop.

**DP Relation:**

```text
ans[0] = 0

ans[i] = ans[i / 2]       if i is even

ans[i] = ans[i / 2] + 1   if i is odd
```

This is also related to **Bit Manipulation**, because dividing an integer by 2 removes its last binary bit.

## Complexity Analysis

### Time Complexity: O(n)

- We execute the loop from `1` to `n`.
- Every iteration performs constant-time operations.
- Each array assignment takes O(1) time.

Therefore:

```text
Time Complexity = O(n)
```

### Space Complexity: O(n)

- We create an array of size `n + 1`.
- We store the number of set bits for every integer.
- No additional data structure is used.

Therefore:

```text
Space Complexity = O(n)
```

**Auxiliary Space:** O(1), excluding the output array.

## Optimization

The brute-force approach counts the set bits of each number independently, which takes O(n log n) time.

Our DP approach reuses previously calculated answers and achieves:

| Approach | Time Complexity | Space Complexity |
|---|---|---|
| Brute Force | O(n log n) | O(n) |
| Dynamic Programming | O(n) | O(n) |

Our solution achieves the required **O(n) linear time complexity** in a single pass.

## Key Takeaways

1. Understand how even and odd numbers behave in binary representation.
2. Use previously calculated results instead of recalculating.
3. Dynamic Programming helps optimize repeated calculations.
4. Dividing by 2 removes the last binary bit.
5. A single loop is sufficient to calculate all answers.

**Pattern:** Dynamic Programming + Bit Manipulation



