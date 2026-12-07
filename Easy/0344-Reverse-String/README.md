# Reverse String

## Problem Statement

Write a function that reverses a string. The input string is given as an array of characters `s`.

You must reverse the string by modifying the input array **in-place** with **O(1) extra memory**.

### Examples

**Example 1:**
```text
Input:  s = ["h","e","l","l","o"]
Output: ["o","l","l","e","h"]
```

**Example 2:**
```text
Input:  s = ["H","a","n","n","a","h"]
Output: ["h","a","n","n","a","H"]
```

### Constraints

- `1 <= s.length <= 10^5`
- `s[i]` is a printable ASCII character.
- The input array must be modified in-place.
- Extra space complexity must be O(1).

---

## Java Solution

```java
class Solution {
    public void reverseString(char[] s) {

        int left = 0;
        int right = s.length - 1;

        while (left < right) {

            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;

            left++;
            right--;
        }
    }
}
```

---

## Approach: Two Pointers

We use the **Two Pointers** technique to reverse the character array without creating another array.

### How It Works

We maintain two pointers:

1. `left`: Starts from the first index (0).
2. `right`: Starts from the last index (`s.length - 1`).

At every iteration:

- Swap the characters at the `left` and `right` positions.
- Move `left` one step forward.
- Move `right` one step backward.
- Continue until both pointers meet or cross each other.

This reverses the array in-place.

---

## Algorithm

1. Initialize `left = 0`.
2. Initialize `right = s.length - 1`.
3. Run a while loop while `left < right`.
4. Store `s[left]` in a temporary variable `temp`.
5. Assign `s[right]` to `s[left]`.
6. Assign `temp` to `s[right]`.
7. Increment `left` by 1.
8. Decrement `right` by 1.
9. Repeat until `left >= right`.
10. The input array is now reversed.

---

## Step-by-Step Traversal

Let's understand the solution using:

```text
s = ["h", "e", "l", "l", "o"]
```

Initially:

```text
left = 0
right = 4
```

### Iteration 1

Swap `s[0]` and `s[4]`.

```text
Before: ["h", "e", "l", "l", "o"]
After:  ["o", "e", "l", "l", "h"]
```

Move pointers:

```text
left = 1
right = 3
```

### Iteration 2

Swap `s[1]` and `s[3]`.

```text
Before: ["o", "e", "l", "l", "h"]
After:  ["o", "l", "l", "e", "h"]
```

Move pointers:

```text
left = 2
right = 2
```

### Iteration 3

Check the condition:

```java
left < right
2 < 2  // false
```

The loop stops.

### Final Output

```text
["o", "l", "l", "e", "h"]
```

The original array is successfully reversed.

---

## Visual Representation

```text
Initial:
 h   e   l   l   o
 ↑               ↑
left            right

After 1st swap:
 o   e   l   l   h
     ↑       ↑
    left    right

After 2nd swap:
 o   l   l   e   h
         ↑
      left/right

Final:
 o   l   l   e   h
```

---

## Pattern Used: Two Pointers

**Pattern:** Two Pointers (Opposite Direction)

### Why Do We Use This Pattern?

The Two Pointers pattern is suitable because:

- We need to reverse the array.
- We can access both ends of the array directly.
- We can swap elements without creating another array.
- Both pointers move towards the center.
- Each pair of elements is swapped only once.

This makes the solution efficient in both time and space.

### Where Else Can We Use This Pattern?

- Valid Palindrome
- Palindrome Linked List (different pointer implementation)
- Two Sum II – Input Array Is Sorted
- Container With Most Water
- Squares of a Sorted Array

---

## Complexity Analysis

### 1. Time Complexity: O(n)

- We use a while loop to swap characters.
- In every iteration, two characters are swapped.
- The pointers move towards the center.
- Therefore, approximately `n / 2` iterations are required.

Ignoring constants:

```text
Time Complexity = O(n)
```

### 2. Space Complexity: O(1)

- We modify the original character array.
- We use only two pointer variables (`left`, `right`).
- We use one temporary character variable (`temp`).
- No additional array or data structure is created.

Therefore:

```text
Space Complexity = O(1)
```

---

## Key Takeaways

- **Technique:** Two Pointers
- **Pointer Direction:** Opposite Direction
- **Data Structure:** Character Array
- **Swapping:** Temporary Variable
- **Time Complexity:** O(n)
- **Space Complexity:** O(1)
- **In-place:** Yes

### Important Learning

The Two Pointers technique helps solve array and string problems efficiently.

Whenever a problem requires reversing an array or comparing elements from opposite ends, consider using two pointers.

---

## LeetCode Information

- **Problem:** Reverse String
- **Platform:** LeetCode
- **Difficulty:** Easy
- **Language:** Java
- **Topic:** String, Array, Two Pointers
- **Approach:** In-place Swapping

**Conclusion:** We successfully reversed the character array using the Two Pointers technique with O(n) time complexity and O(1) extra space complexity.