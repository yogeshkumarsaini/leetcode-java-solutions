/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<String> binaryTreePaths(TreeNode root) {
       List<String> result = new ArrayList<>();
        StringBuilder path = new StringBuilder();

        dfs(root, path, result);

        return result;
    }

    private void dfs(TreeNode root, StringBuilder path, List<String> result) {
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