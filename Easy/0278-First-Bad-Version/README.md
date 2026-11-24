# 278. First Bad Version

## Problem Statement

You are given `n` versions of a product, numbered from `1` to `n`.

Each version is developed based on the previous version. If a version is bad, all versions after it are also bad.

You are given an API:

```java
boolean isBadVersion(int version);
```

This API returns `true` if the given version is bad and `false` otherwise.

Your task is to find the **first bad version** while minimizing the number of API calls.

---

## Example 1

**Input:**
```text
n = 5, bad = 4
```

**Output:**
```text
4
```

**Explanation:**

- `isBadVersion(3)` → `false`
- `isBadVersion(5)` → `true`
- `isBadVersion(4)` → `true`

Version `4` is the first bad version.

## Example 2

**Input:**
```text
n = 1, bad = 1
```

**Output:**
```text
1
```

---

## Java Solution

```java
/* The isBadVersion API is defined in the parent class VersionControl.
   boolean isBadVersion(int version);
*/

public class Solution extends VersionControl {

    public int firstBadVersion(int n) {
        int low = 1;
        int high = n;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (isBadVersion(mid)) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }
}
```

---

## Approach: Binary Search

We use **Binary Search** to find the first bad version instead of checking every version one by one.

Since all versions after the first bad version are also bad, the versions follow a predictable pattern:

```text
Good Good Good Bad Bad Bad
```

Instead of checking every version, we repeatedly divide the search range into half.

### How it works

1. Initialize `low = 1` and `high = n`.
2. Calculate the middle version using:
   `mid = low + (high - low) / 2`
3. Check whether `mid` is a bad version using `isBadVersion(mid)`.
4. If `mid` is bad, the first bad version could be `mid` or somewhere before it. Set `high = mid`.
5. If `mid` is good, the first bad version must be after `mid`. Set `low = mid + 1`.
6. Repeat until `low == high`.
7. Return `low`, which represents the first bad version.

---

## Algorithm

1. Set `low = 1`.
2. Set `high = n`.
3. While `low < high`:
   - Calculate `mid`.
   - Call `isBadVersion(mid)`.
   - If `true`, update `high = mid`.
   - If `false`, update `low = mid + 1`.
4. Return `low`.

---

## Step-by-Step Traversal

**Input:** `n = 5`, first bad version = `4`

Initial range:

```text
low = 1, high = 5
```

### Step 1

Calculate middle:

```text
mid = 1 + (5 - 1) / 2
mid = 3
```

API call:

```text
isBadVersion(3) → false
```

Version `3` is good, so the first bad version must be after `3`.

Update:

```text
low = mid + 1 = 4
high = 5
```

Remaining range:

```text
4  5
```

### Step 2

Calculate middle:

```text
mid = 4 + (5 - 4) / 2
mid = 4
```

API call:

```text
isBadVersion(4) → true
```

Version `4` is bad. The first bad version could be `4` or earlier.

Update:

```text
low = 4
high = 4
```

### Step 3

Now:

```text
low == high
```

The loop terminates.

**Output:**

```text
4
```

---

## Traversal Table

| Step | low | high | mid | API Result | Update |
|---|---:|---:|---:|---|---|
| 1 | 1 | 5 | 3 | false (Good) | `low = 4` |
| 2 | 4 | 5 | 4 | true (Bad) | `high = 4` |
| 3 | 4 | 4 | - | Loop ends | Return `4` |

---

## Why This Pattern?

### Pattern: Binary Search on Answer

We use **Binary Search** because the versions have a monotonic property:

```text
Good Good Good Bad Bad Bad
```

Once a version becomes bad, every subsequent version is bad.

This means we can eliminate half of the possible versions after every API call.

- If the middle version is good, eliminate the left half including `mid`.
- If the middle version is bad, eliminate the right half excluding `mid`.

We keep `mid` in the search range when it is bad because it might be the first bad version.

This approach avoids checking all versions and minimizes the number of API calls.

---

## Complexity Analysis

### Time Complexity: O(log n)

Binary Search divides the search range into half in every iteration.

Therefore, the number of API calls and iterations is approximately:

```text
O(log n)
```

### Space Complexity: O(1)

We use only a few variables:

- `low`
- `high`
- `mid`

No additional data structures are used.

Therefore, auxiliary space complexity is:

```text
O(1)
```

---

## Key Takeaways

- **Algorithm:** Binary Search
- **Pattern:** Binary Search on Answer / Monotonic Search
- **Data Structure:** None
- **Time Complexity:** O(log n)
- **Space Complexity:** O(1)
- **Goal:** Minimize API calls
- **Important:** Use `low < high` to avoid unnecessary iterations and return `low` when the search ends.

---
```
