# Range Sum Query - Immutable (LeetCode 303)

## Problem Statement

Given an integer array `nums`, implement the `NumArray` class to answer
multiple queries. For each query `sumRange(left, right)`, return the sum
of all elements from index `left` to index `right`, inclusive.

## Java Solution

``` java
class NumArray {

    private int[] prefixSum;

    public NumArray(int[] nums) {
        prefixSum = new int[nums.length + 1];

        for (int i = 0; i < nums.length; i++) {
            prefixSum[i + 1] = prefixSum[i] + nums[i];
        }
    }

    public int sumRange(int left, int right) {
        return prefixSum[right + 1] - prefixSum[left];
    }
}
```

## Approach: Prefix Sum

We use the **Prefix Sum** technique. A prefix sum stores the cumulative
sum of array elements from the beginning up to a particular position.

Instead of adding the elements again for every query, we calculate
cumulative sums once in the constructor. Each query can then be answered
with one subtraction.

### Prefix Sum Formula

Define:

`prefixSum[i] = nums[0] + nums[1] + ... + nums[i - 1]`

So `prefixSum` has one extra element:

-   `prefixSum[0] = 0`
-   `prefixSum[1] = nums[0]`
-   `prefixSum[2] = nums[0] + nums[1]`
-   and so on.

The sum from `left` to `right` (inclusive) is:

`sumRange(left, right) = prefixSum[right + 1] - prefixSum[left]`

We use `right + 1` because `prefixSum[i]` contains elements only up to
index `i - 1`.

## Step-by-Step Algorithm

### 1. Initialize the prefix array

Create an array of size `nums.length + 1`.

The first element remains `0`, which represents the sum of zero
elements.

### 2. Build the prefix sum

Traverse the original array from left to right:

`prefixSum[i + 1] = prefixSum[i] + nums[i]`

At every step, add the current number to the previous cumulative sum.

### 3. Answer each query

For `sumRange(left, right)`, subtract the sum before `left` from the
cumulative sum through `right`:

`prefixSum[right + 1] - prefixSum[left]`

This returns the required inclusive range sum in constant time.

## Step-by-Step Traversal

Example:

`nums = [-2, 0, 3, -5, 2, -1]`

Initially:

`prefixSum = [0, 0, 0, 0, 0, 0, 0]`

  i     nums\[i\] Calculation   Updated prefixSum
  --- ----------- ------------- ------------------------------
  0            -2 0 + (-2)      \[0, -2, 0, 0, 0, 0, 0\]
  1             0 -2 + 0        \[0, -2, -2, 0, 0, 0, 0\]
  2             3 -2 + 3        \[0, -2, -2, 1, 0, 0, 0\]
  3            -5 1 + (-5)      \[0, -2, -2, 1, -4, 0, 0\]
  4             2 -4 + 2        \[0, -2, -2, 1, -4, -2, 0\]
  5            -1 -2 + (-1)     \[0, -2, -2, 1, -4, -2, -3\]

Final prefix array:

`prefixSum = [0, -2, -2, 1, -4, -2, -3]`

### Query 1: `sumRange(0, 2)`

`prefixSum[3] - prefixSum[0]`

`= 1 - 0 = 1`

### Query 2: `sumRange(2, 5)`

`prefixSum[6] - prefixSum[2]`

`= -3 - (-2) = -1`

### Query 3: `sumRange(0, 5)`

`prefixSum[6] - prefixSum[0]`

`= -3 - 0 = -3`

Output:

`[null, 1, -1, -3]`

## Why Use the Prefix Sum Pattern?

A straightforward solution would loop from `left` to `right` for every
query. That takes `O(n)` time per query.

Here, the array does not change after construction, and many range-sum
queries may be asked. Prefix Sum lets us do the initial work once and
answer every later query with a subtraction.

This pattern is useful for:

-   Repeated range-sum queries on an immutable array.
-   Quickly calculating the sum of a subarray.
-   Problems involving cumulative totals or running sums.
-   2D matrix range-sum problems (with a 2D prefix sum).

## Complexity Analysis

Let `n` be the number of elements in `nums`.

  -----------------------------------------------------------------------
  Operation               Time Complexity         Explanation
  ----------------------- ----------------------- -----------------------
  Constructor             `O(n)`                  Traverses the array
                                                  once to build prefix
                                                  sums.

  `sumRange()`            `O(1)`                  Uses two array accesses
                                                  and one subtraction.

  `q` queries             `O(q)`                  Each query takes
                                                  constant time.

  Total                   `O(n + q)`              One preprocessing pass
                                                  plus all queries.
  -----------------------------------------------------------------------

**Space Complexity: `O(n)`**

The `prefixSum` array stores `n + 1` values. No additional data
structure proportional to the input is used.

## Key Takeaways

-   **Pattern:** Prefix Sum (Cumulative Sum).
-   **Preprocessing:** Build the prefix array once in `O(n)`.
-   **Query:** Use `prefixSum[right + 1] - prefixSum[left]`.
-   **Query time:** `O(1)`.
-   **Extra space:** `O(n)`.
-   **Why this approach:** It avoids recalculating the same range sums
    for repeated queries.
