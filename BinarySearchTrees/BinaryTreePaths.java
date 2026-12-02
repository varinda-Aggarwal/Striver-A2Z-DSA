
/*
Problem: Binary Tree Paths (LeetCode 257)

Description: Given the root of a binary tree, return all root-to-leaf paths in any order. A leaf node is a node that has no left or right child.

Example:
Input: root = [1,2,3,null,5]
Output: ["1->2->5", "1->3"]

Approach: Recursive DFS (String Concatenation)

Explanation:
1. Traverse the binary tree recursively using DFS.
2. If the current node is null, return.
3. If the current node is a leaf node:
   - Append its value to the current path.
   - Add the complete path to the answer list.
4. Otherwise, recursively explore the left and right subtrees.
5. Append the current node's value followed by "->" before making recursive calls.
6. Continue until all root-to-leaf paths are collected.

Time Complexity: O(n * h)
Space Complexity: O(h) auxiliary space

n = Number of nodes
h = Height of the tree
*/

package BinarySearchTrees;
import java.util.*;
public class BinaryTreePaths{

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
    }

    public void helper(TreeNode root, List<String> ans, String s) {
        if (root == null) return;     // Base case: Empty node

        // Check if current node is a leaf node
        if (root.left == null && root.right == null) {
            s = s + root.val;    // Append leaf node value and store the path
            ans.add(s);
            return;
        }

        // Recursively explore left and right subtrees
        helper(root.left, ans, s + root.val + "->");
        helper(root.right, ans, s + root.val + "->");
    }

    public List<String> binaryTreePaths(TreeNode root) {
        List<String> ans = new ArrayList<>();
        helper(root, ans, "");
        return ans;
    }
}
