# 283. Move Zeroes

## 📌 Problem Statement

Given an integer array `nums`, move all `0`'s to the end of the array while maintaining the relative order of the non-zero elements.

The operation must be performed **in-place**, without making a copy of the array.

### Example 1

**Input:**
```text
nums = [0, 1, 0, 3, 12]
```

**Output:**
```text
[1, 3, 12, 0, 0]
```

### Example 2

**Input:**
```text
nums = [0]
```

**Output:**
```text
[0]
```

---

## 💡 Approach: Two Pointers (In-Place Swapping)

We use the **Two Pointers** technique to move all non-zero elements to the beginning of the array while keeping their relative order unchanged.

We maintain two pointers:

- `i` → traverses the entire array and checks each element.
- `index` → keeps track of the position where the next non-zero element should be placed.

Whenever `nums[i] != 0`, we swap `nums[i]` with `nums[index]` and increment `index`.

This approach modifies the original array directly without creating another array.

---

## 💻 Java Solution

```java
class Solution {
    public void moveZeroes(int[] nums) {
        int index = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                int temp = nums[index];
                nums[index] = nums[i];
                nums[i] = temp;
                index++;
            }
        }
    }
}
```

---

## 🔍 Code Explanation

### 1. Initialize the pointer

```java
int index = 0;
```

`index` represents the position where the next non-zero element should be placed.

Initially, it points to the first position of the array.

### 2. Traverse the array

```java
for (int i = 0; i < nums.length; i++)
```

The `i` pointer traverses every element of the array from left to right.

### 3. Check for non-zero elements

```java
if (nums[i] != 0)
```

If the current element is non-zero, it needs to be positioned at the next available non-zero position.

### 4. Swap elements

```java
int temp = nums[index];
nums[index] = nums[i];
nums[i] = temp;
```

We swap the current non-zero element with the element at `index`.

This moves the non-zero element forward and pushes a zero toward the end whenever necessary.

### 5. Increment the pointer

```java
index++;
```

After placing a non-zero element, we move `index` to the next position where another non-zero element can be placed.

---

## 🧠 Step-by-Step Traversal

**Input:**

```text
nums = [0, 1, 0, 3, 12]
```

Initially:

```text
index = 0
```

| Iteration | `i` | `nums[i]` | Action | Array |
|---|---:|---:|---|---|
| 1 | 0 | 0 | Skip (zero) | `[0, 1, 0, 3, 12]` |
| 2 | 1 | 1 | Swap `nums[1]` with `nums[0]` | `[1, 0, 0, 3, 12]` |
| 3 | 2 | 0 | Skip (zero) | `[1, 0, 0, 3, 12]` |
| 4 | 3 | 3 | Swap `nums[3]` with `nums[1]` | `[1, 3, 0, 0, 12]` |
| 5 | 4 | 12 | Swap `nums[4]` with `nums[2]` | `[1, 3, 12, 0, 0]` |

### Final Output

```text
[1, 3, 12, 0, 0]
```

All non-zero elements are moved to the beginning of the array, and all zeros are placed at the end.

The relative order of non-zero elements remains unchanged.

---

## 🔄 Visual Understanding

### Initial Array

```text
[0, 1, 0, 3, 12]
```

### After Processing `1`

```text
[1, 0, 0, 3, 12]
```

### After Processing `3`

```text
[1, 3, 0, 0, 12]
```

### After Processing `12`

```text
[1, 3, 12, 0, 0]
```

---

## 📋 Algorithm

1. Initialize `index = 0`.
2. Traverse the array using `i` from `0` to `nums.length - 1`.
3. If `nums[i]` is non-zero:
   - Swap `nums[i]` with `nums[index]`.
   - Increment `index`.
4. Continue until the entire array is traversed.
5. The array will contain all non-zero elements in their original order, followed by zeros.

---

## 📊 Complexity Analysis

### Time Complexity: O(n)

- We traverse the array only once.
- Each element is checked at most once.
- Swapping takes constant time, O(1).

Therefore, the total time complexity is **O(n)**, where `n` is the length of the array.

### Space Complexity: O(1)

- We use only two pointers (`i` and `index`) and one temporary variable (`temp`).
- No additional array or data structure is created.

Therefore, the auxiliary space complexity is **O(1)**.

---

## 🎯 Pattern Used: Two Pointers

### Why Two Pointers?

The **Two Pointers** pattern is used because we need to process the array in-place while maintaining the order of non-zero elements.

- `i` is the traversal pointer.
- `index` is the placement pointer.

The traversal pointer finds non-zero elements, while the placement pointer determines where they should go.

This helps us avoid creating an extra array and reduces space complexity to O(1).

### Where can this pattern be used?

- Move Zeroes
- Remove Duplicates from Sorted Array
- Remove Element
- Move elements in an array
- Partitioning arrays
- Separating elements based on conditions

---

## 🚀 Optimization (Follow-up)

This solution minimizes unnecessary operations by skipping swaps whenever possible.

When `index == i`, the current non-zero element is already in its correct position, so the swap is effectively a self-swap.

The solution is already optimal in terms of asymptotic complexity:

- **Time:** O(n)
- **Space:** O(1)

---

## 🏆 Key Takeaways

- Used the **Two Pointers** pattern.
- Modified the array in-place.
- Preserved the relative order of non-zero elements.
- Avoided using an extra array.
- Achieved O(n) time complexity.
- Achieved O(1) auxiliary space complexity.

---
```
