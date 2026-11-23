
# 257. Binary Tree Paths

## Problem Statement

Given the root of a binary tree, return all root-to-leaf paths in any order.

A leaf is a node that has no children.

### Example 1

**Input:**
```text
root = [1,2,3,null,5]
```

**Output:**
```text
["1->2->5","1->3"]
```

### Example 2

**Input:**
```text
root = [1]
```

**Output:**
```text
["1"]
```

### Constraints

- The number of nodes in the tree is in the range `[1, 100]`.
- `-100 <= Node.val <= 100`

---

## Java Solution

```java
class Solution {
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> result = new ArrayList<>();
        StringBuilder path = new StringBuilder();

        dfs(root, path, result);

        return result;
    }

    private void dfs(TreeNode root, StringBuilder path,
                     List<String> result) {
        if (root == null) {
            return;
        }

        int len = path.length();

        if (len > 0) {
            path.append("->");
        }

        path.append(root.val);

        // Leaf node
        if (root.left == null && root.right == null) {
            result.add(path.toString());
        } else {
            dfs(root.left, path, result);
            dfs(root.right, path, result);
        }

        // Backtrack: restore previous path
        path.setLength(len);
    }
}
```

---

## Approach: DFS + Backtracking

We use **Depth-First Search (DFS)** with **Backtracking** to find every root-to-leaf path in the binary tree.

### How it works

1. Start traversal from the root node.
2. Use a `StringBuilder` to construct the current path.
3. Append the current node value to the path.
4. If the node is a leaf, save the path in the result list.
5. Otherwise, recursively explore the left and right subtrees.
6. After exploring the children, backtrack by restoring the previous path length.

We use `StringBuilder` instead of repeatedly creating strings because it allows us to efficiently modify the current path.

---

## Algorithm

1. Create an empty `List<String>` to store all root-to-leaf paths.
2. Create an empty `StringBuilder` to maintain the current path.
3. Call the recursive `dfs()` function.
4. If the current node is `null`, return.
5. Store the current path length in `len`.
6. If the path is not empty, append `"->"`.
7. Append the current node value.
8. If the current node is a leaf:
   - Convert the current path into a String.
   - Add it to the result list.
9. Otherwise:
   - Traverse the left child.
   - Traverse the right child.
10. Restore the original path using `path.setLength(len)`.
11. Return the result list.

---

## Step-by-Step Traversal

### Input Tree

```text
        1
       / \
      2   3
       \
        5
```

Input:

```text
root = [1,2,3,null,5]
```

### Step 1: Start at Root (1)

- Current path is empty.
- Append `1`.

```text
Path = "1"
```

Node `1` is not a leaf, so explore the left subtree.

### Step 2: Visit Node (2)

- Append `"->"` and `2`.

```text
Path = "1->2"
```

Node `2` is not a leaf, so explore its children.

### Step 3: Visit Node (5)

- Append `"->"` and `5`.

```text
Path = "1->2->5"
```

Node `5` is a leaf because it has no children.

- Add `"1->2->5"` to the result list.

```text
Result = ["1->2->5"]
```

Backtrack to node `2` by restoring the previous path length.

### Step 4: Backtrack to Node (1)

After completing the left subtree, restore the path to:

```text
Path = "1"
```

Now explore the right subtree.

### Step 5: Visit Node (3)

- Append `"->"` and `3`.

```text
Path = "1->3"
```

Node `3` is a leaf.

- Add `"1->3"` to the result list.

```text
Result = ["1->2->5", "1->3"]
```

### Step 6: Final Result

```text
["1->2->5", "1->3"]
```

---

## Traversal Visualization

```text
        1
       / \
      2   3
       \
        5

DFS Traversal:

1
|
|-- 2
|   |
|   |-- 5  --> Save "1->2->5"
|
|-- 3      --> Save "1->3"

Final Result:
["1->2->5", "1->3"]
```

---

## Why Backtracking?

Backtracking is necessary because we use the same `StringBuilder` for all paths.

When exploring the left subtree, the path becomes:

```text
1->2->5
```

After completing that path, we must remove the added characters and restore the path to:

```text
1
```

Now we can explore the right subtree without including the left subtree's nodes.

```java
path.setLength(len);
```

This line restores the previous path length.

Without backtracking, nodes from one path could incorrectly appear in another path.

---

## Pattern Used

### DFS (Depth-First Search) + Backtracking

**DFS (Depth-First Search):**

- Traverses the tree deeply before moving to the next branch.
- Uses recursion to visit nodes.
- Explores left and right subtrees.

**Backtracking:**

- Maintains the current path.
- Restores the previous state after completing a subtree.
- Allows us to reuse the same `StringBuilder` for different paths.

### Why this pattern?

This pattern is useful when we need to:

- Find all paths in a tree.
- Generate root-to-leaf paths.
- Explore multiple possible choices.
- Maintain a temporary state during recursive traversal.
- Undo changes before exploring another branch.

Similar problems:

- Path Sum II
- All Paths From Source to Target
- Binary Tree Paths
- Permutations
- Combination Sum

---

## Complexity Analysis

Let:

- `N` = number of nodes in the tree.
- `H` = height of the tree.

### Time Complexity: O(N²) in the worst case

- DFS visits each node once: `O(N)`.
- Constructing and storing a complete path requires copying the path string.
- In the worst case, a tree can be skewed, and the path length can be `O(N)`.
- Across the nodes, path construction and string copying can cost `O(N²)` in the worst case.

Therefore, the worst-case time complexity is:

```text
O(N²)
```

### Space Complexity: O(N²) in the worst case

- Recursion stack: `O(H)`, which can be `O(N)` for a skewed tree.
- `StringBuilder`: `O(H)`.
- Result storage: In the worst case, a skewed tree contains one path with `O(N)` characters, while a balanced tree may produce many paths whose combined lengths can be `O(N log N)`.

A conservative worst-case bound for the output and temporary storage combined is:

```text
O(N²)
```

---

## Key Takeaways

- Use DFS to explore root-to-leaf paths.
- Use `StringBuilder` to build paths efficiently.
- Identify leaf nodes using `left == null && right == null`.
- Save the path when a leaf node is reached.
- Use backtracking to restore the previous path.
- This problem follows the **DFS + Backtracking** pattern.

---
```

---

### Quick revision (interview)

| Concept | Used |
|---|---|
| Data Structure | Binary Tree |
| Traversal | DFS |
| Pattern | <text color="success" weight="medium">DFS + Backtracking</text> |
| Helper | Recursive method |
| Path storage | StringBuilder |
| Leaf condition | `left == null && right == null` |
| Restore state | `path.setLength(len)` |
| Worst-case Time | O(N²) |
| Worst-case Space | O(N²) |

<text color="success" weight="medium">Important:</text> `path.setLength(len)` is the key backtracking step. It restores the previous path before moving to another subtree.

Agar chaho, main tumhare next LeetCode problem ka bhi isi format mein complete GitHub README.md bana dunga.