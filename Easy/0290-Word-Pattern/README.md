# 290. Word Pattern

## Problem Statement

Given a pattern and a string `s`, determine whether `s` follows the same pattern.

A valid pattern requires a **bijection** between each character in `pattern` and each word in `s`.

- Each character must map to exactly one word.
- Each word must map to exactly one character.
- No two characters can map to the same word.
- No two words can map to the same character.

### Example 1

**Input:**
```text
pattern = "abba"
s = "dog cat cat dog"
```

**Output:**
```text
true
```

**Explanation:**

- `a` maps to `"dog"`.
- `b` maps to `"cat"`.

The mapping is consistent in both directions.

### Example 2

**Input:**
```text
pattern = "abba"
s = "dog cat cat fish"
```

**Output:**
```text
false
```

**Explanation:**

The character `a` maps to `"dog"` at the beginning, but maps to `"fish"` at the end. Therefore, the pattern is not valid.

### Example 3

**Input:**
```text
pattern = "aaaa"
s = "dog cat cat dog"
```

**Output:**
```text
false
```

**Explanation:**

The character `a` must map to the same word every time. However, the words are not all the same.

---

## Java Solution

```java
class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");

        if (pattern.length() != words.length) {
            return false;
        }

        HashMap<Character, String> charToWord = new HashMap<>();
        HashMap<String, Character> wordToChar = new HashMap<>();

        for (int i = 0; i < pattern.length(); i++) {
            char ch = pattern.charAt(i);
            String word = words[i];

            if (charToWord.containsKey(ch)) {
                if (!charToWord.get(ch).equals(word)) {
                    return false;
                }
            }

            if (wordToChar.containsKey(word)) {
                if (wordToChar.get(word) != ch) {
                    return false;
                }
            }

            charToWord.put(ch, word);
            wordToChar.put(word, ch);
        }

        return true;
    }
}
```

---

## Approach: Two HashMaps (Bidirectional Mapping)

We use two HashMaps to maintain a one-to-one relationship between characters and words.

### 1. Character-to-Word Mapping

```java
HashMap<Character, String> charToWord = new HashMap<>();
```

This map stores which word is assigned to each character.

For example:

```text
a -> dog
b -> cat
```

If a character has already been mapped, it must always map to the same word.

### 2. Word-to-Character Mapping

```java
HashMap<String, Character> wordToChar = new HashMap<>();
```

This map stores which character is assigned to each word.

For example:

```text
dog -> a
cat -> b
```

This reverse mapping ensures that two different characters cannot map to the same word.

### 3. Why Do We Need Two HashMaps?

Using only one HashMap is not enough because it checks only one direction of the mapping.

For example:

```text
pattern = "abba"
s = "dog dog dog dog"
```

If we only check character-to-word mapping, the mapping may appear valid:

```text
a -> dog
b -> dog
```

But this violates the bijection because both `a` and `b` map to the same word `"dog"`.

The second HashMap prevents this problem by checking the reverse mapping as well.

---

## Algorithm

1. Split the string `s` into words using `split(" ")`.
2. Compare the number of words with the length of the pattern.
3. If both lengths are different, return `false`.
4. Create two HashMaps:
   - `charToWord` to map characters to words.
   - `wordToChar` to map words to characters.
5. Traverse the pattern and words simultaneously using a loop.
6. For each character and word pair:
   - If the character already exists in `charToWord`, check whether it maps to the same word. If not, return `false`.
   - If the word already exists in `wordToChar`, check whether it maps to the same character. If not, return `false`.
   - Store the mapping in both HashMaps.
7. If all pairs are valid, return `true`.

---

## Step-by-Step Traversal

### Input

```text
pattern = "abba"
s = "dog cat cat dog"
```

After splitting:

```text
words = ["dog", "cat", "cat", "dog"]
```

### Initial State

```text
charToWord = {}
wordToChar = {}
```

### Iteration 1

```text
i = 0
ch = 'a'
word = "dog"
```

- `a` does not exist in `charToWord`.
- `"dog"` does not exist in `wordToChar`.
- Store both mappings.

```text
charToWord = {a -> dog}
wordToChar = {dog -> a}
```

### Iteration 2

```text
i = 1
ch = 'b'
word = "cat"
```

- `b` does not exist in `charToWord`.
- `"cat"` does not exist in `wordToChar`.
- Store both mappings.

```text
charToWord = {a -> dog, b -> cat}
wordToChar = {dog -> a, cat -> b}
```

### Iteration 3

```text
i = 2
ch = 'b'
word = "cat"
```

- `b` already exists in `charToWord`.
- `b` maps to `"cat"`, which matches.
- `"cat"` already exists in `wordToChar`.
- `"cat"` maps to `b`, which also matches.

No conflict occurs.

```text
charToWord = {a -> dog, b -> cat}
wordToChar = {dog -> a, cat -> b}
```

### Iteration 4

```text
i = 3
ch = 'a'
word = "dog"
```

- `a` already exists in `charToWord`.
- `a` maps to `"dog"`, which matches.
- `"dog"` already exists in `wordToChar`.
- `"dog"` maps to `a`, which matches.

No conflict occurs.

```text
charToWord = {a -> dog, b -> cat}
wordToChar = {dog -> a, cat -> b}
```

### Final Result

All character-word pairs are valid and consistent in both directions.

```text
Output: true
```

---

## Traversal Table

| Index | Character | Word | Result |
|---|---|---|---|
| 0 | `a` | `dog` | New mapping |
| 1 | `b` | `cat` | New mapping |
| 2 | `b` | `cat` | Existing mapping matches |
| 3 | `a` | `dog` | Existing mapping matches |

---

## Dry Run: Invalid Mapping

### Input

```text
pattern = "abba"
s = "dog cat cat fish"
```

| Index | Character | Word | Result |
|---|---|---|---|
| 0 | `a` | `dog` | Store `a -> dog` |
| 1 | `b` | `cat` | Store `b -> cat` |
| 2 | `b` | `cat` | Valid existing mapping |
| 3 | `a` | `fish` | Mapping conflict |

At index `3`, character `a` is already mapped to `"dog"`, but the current word is `"fish"`.

```text
a -> dog
a -> fish  // Conflict
```

Therefore:

```text
Output: false
```

---

## Pattern Used

**Pattern: HashMap + Bidirectional Mapping (Bijection)**

### Why This Pattern?

This problem is about maintaining a one-to-one relationship between two different data types:

- Characters from `pattern`.
- Words from `s`.

A single map checks one direction, but a bijection requires both directions to be valid.

We use two HashMaps to guarantee:

1. One character always maps to the same word.
2. One word always maps to the same character.
3. No duplicate or conflicting mappings are allowed.

### When to Use This Pattern?

Use bidirectional HashMaps when a problem requires:

- One-to-one mapping between two entities.
- Matching characters with words.
- Checking whether two strings are isomorphic.
- Matching elements from two sequences.
- Maintaining a unique relationship between keys and values.

**Similar LeetCode Problems:**

- Isomorphic Strings (205)
- Word Pattern (290)
- Find and Replace Pattern (890)

---

## Complexity Analysis

Let:

- `n` = length of the pattern.
- `m` = length of the string `s`.

### Time Complexity

<code>O(m + n)</code>

- `split(" ")` processes the string `s` and creates the words array: `O(m)`.
- The loop traverses the pattern once: `O(n)`.
- HashMap operations (`containsKey`, `get`, `put`) take `O(1)` average time.

Therefore, the overall time complexity is:

**O(m + n)**

### Space Complexity

<code>O(m + n)</code>

- `words` array requires space for the extracted words: `O(m)` in terms of the total string content.
- `charToWord` stores at most 26 lowercase characters and their words.
- `wordToChar` stores the unique words.

Therefore, the overall auxiliary space complexity, including the split array and maps, is:

**O(m + n)**

---

## Key Takeaway

The main idea is to use **two HashMaps** to verify a bijection between pattern characters and words.

- `charToWord` checks character-to-word consistency.
- `wordToChar` checks word-to-character consistency.
- Both mappings must agree at every index.

This solution checks the pattern in a single traversal and efficiently detects mapping conflicts.

---
```
