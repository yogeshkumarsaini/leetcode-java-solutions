# Reverse Vowels of a String

**LeetCode Problem:** Reverse Vowels of a String\
**Difficulty:** Easy\
**Language:** Java\
**Pattern:** Two Pointers\
**Technique:** In-Place Swapping

------------------------------------------------------------------------

## Problem Statement

Given a string `s`, reverse only the vowels in the string and return the
resulting string.

The vowels are `a`, `e`, `i`, `o`, and `u`. They can appear in both
uppercase and lowercase, and may occur multiple times. All consonants
and other characters must remain in their original positions.

### Examples

**Example 1**

``` text
Input:  s = "IceCreAm"
Output: "AceCreIm"
```

Explanation: The vowels are `I`, `e`, `e`, and `A`. Reversing their
order gives `A`, `e`, `e`, and `I`.

**Example 2**

``` text
Input:  s = "leetcode"
Output: "leotcede"
```

------------------------------------------------------------------------

## Java Solution

``` java
class Solution {
    public String reverseVowels(String s) {
        char[] arr = s.toCharArray();

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            // Find the next vowel from the left.
            while (left < right && !isVowel(arr[left])) {
                left++;
            }

            // Find the next vowel from the right.
            while (left < right && !isVowel(arr[right])) {
                right--;
            }

            // Swap the two vowels.
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        return new String(arr);
    }

    private boolean isVowel(char ch) {
        return "aeiouAEIOU".indexOf(ch) != -1;
    }
}
```

------------------------------------------------------------------------

## Approach: Two Pointers

We use two pointers to find vowels from opposite ends of the string.

-   `left` starts at index `0` and moves towards the right.
-   `right` starts at the last index and moves towards the left.
-   Move `left` forward until it points to a vowel.
-   Move `right` backward until it points to a vowel.
-   Swap the vowels at these positions.
-   Move both pointers inward and repeat until they meet or cross.

The characters that are not vowels are skipped, so they remain in their
original positions. Only vowel positions are swapped.

### Why use the Two Pointers pattern?

The task requires reversing the order of selected characters (vowels),
while leaving all other characters unchanged.

Two pointers are suitable because: 1. We can search for the next vowel
from both ends at the same time. 2. We can swap the outermost remaining
vowels. 3. Each pointer only moves in one direction, so the string is
traversed efficiently. 4. We do not need an additional collection to
store all vowels.

This gives a linear-time solution.

------------------------------------------------------------------------

## Algorithm

1.  Convert the input string into a character array using
    `toCharArray()`, because Java strings are immutable.
2.  Initialize `left = 0`.
3.  Initialize `right = arr.length - 1`.
4.  Continue while `left < right`:
    -   Move `left` forward while it is before `right` and the current
        character is not a vowel.
    -   Move `right` backward while it is after `left` and the current
        character is not a vowel.
    -   Swap `arr[left]` and `arr[right]`.
    -   Increment `left` and decrement `right`.
5.  Convert the character array back into a string using
    `new String(arr)`.
6.  Return the resulting string.

------------------------------------------------------------------------

## Step-by-Step Dry Run

Consider:

``` text
s = "IceCreAm"
```

Initial character array:

``` text
Index:  0 1 2 3 4 5 6 7
Chars:  I c e C r e A m
        ^             ^
      left          right
```

  -------------------------------------------------------------------------
  Step                    Left pointer        Right pointer Action
  --------------- -------------------- -------------------- ---------------
  1                            0 (`I`)              7 (`m`) `m` is not a
                                                            vowel; move
                                                            right to 6
                                                            (`A`).

  2                            0 (`I`)              6 (`A`) Both are
                                                            vowels; swap
                                                            `I` and `A`.

  3                            1 (`c`)              5 (`e`) Move left to 2
                                                            (`e`); right is
                                                            already at
                                                            vowel `e`.

  4                            2 (`e`)              5 (`e`) Swap the two
                                                            vowels; the
                                                            string remains
                                                            the same at
                                                            these
                                                            positions.

  5                                  3                    4 Pointers
                                                            meet/cross;
                                                            stop.
  -------------------------------------------------------------------------

Array after the swaps:

``` text
A c e C r e I m
```

Final output:

``` text
"AceCreIm"
```

------------------------------------------------------------------------

## Vowel Checking

``` java
private boolean isVowel(char ch) {
    return "aeiouAEIOU".indexOf(ch) != -1;
}
```

-   `indexOf(ch)` searches for the character in the vowel string.
-   If the character exists, `indexOf()` returns its index (a value
    greater than or equal to `0`).
-   If it does not exist, it returns `-1`.
-   Therefore, `!= -1` means the character is a vowel.
-   Including both lowercase and uppercase vowels makes the check
    case-sensitive-safe.

------------------------------------------------------------------------

## Complexity Analysis

Let `n` be the length of the input string.

### Time Complexity: O(n)

-   Converting the string to a character array takes `O(n)`.
-   The `left` pointer moves only from left to right.
-   The `right` pointer moves only from right to left.
-   Each pointer traverses at most the array once.
-   Each vowel check uses `indexOf()` on a fixed string of 10
    characters, so it takes constant time, `O(1)`.

Therefore, the overall time complexity is **O(n)**.

### Auxiliary Space Complexity: O(1)

The algorithm uses only: - Two integer pointers (`left` and `right`). -
One temporary character (`temp`).

Therefore, the algorithm uses **O(1) auxiliary space**, excluding the
character array created from the input string.

**Important Java note:** `toCharArray()` creates a new array of length
`n`, so the total additional space including that array is **O(n)**. The
algorithm itself uses O(1) auxiliary variables.

------------------------------------------------------------------------

## Pattern Summary

  Item                Details
  ------------------- --------------------------------------
  Pattern             Two Pointers
  Technique           In-Place Swapping
  Pointer movement    One from the start, one from the end
  Data structure      Character array
  Time Complexity     O(n)
  Auxiliary Space     O(1), excluding the character array
  Total Extra Space   O(n), including the character array

### Key Takeaway

Whenever a problem asks you to reverse or swap selected elements from
opposite ends of an array or string, consider the **Two Pointers**
pattern.

In this problem, the pointers skip non-vowels and swap only vowels. This
preserves every consonant's position while reversing the vowel order.
