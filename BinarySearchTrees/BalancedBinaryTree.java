
/*
Problem: Balanced Binary Tree (LeetCode 110)
Description: Given a binary tree, determine whether it is height-balanced. A binary tree is height-balanced if, for every node, the difference between the heights of its left and right subtrees is not more than 1.

Example:
Input: root = [3,9,20,null,null,15,7]
Output: true

Approach: Optimized DFS (Bottom-Up Approach)

Explanation:
1. Calculate the height of the left subtree.
2. If left subtree returns -1, it means it is unbalanced. So, immediately return -1.
3. Similarly, calculate the height of the right subtree.
4. If right subtree returns -1, immediately return -1.
5. Check the difference between left and right heights. If Math.abs(left - right) > 1, return -1.
6. Otherwise, return the height of the current node.
7. In isBalanced(), if height(root) returns -1, the tree is unbalanced; otherwise, it is balanced.

Time Complexity: O(n)
Space Complexity: O(h)

n = Number of nodes
h = Height of the tree (recursion stack)
*/

package BinarySearchTrees;
public class BalancedBinaryTree {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
    }

    public int height(TreeNode root) {
        if (root == null) return 0;

        int left = height(root.left);
        if (left == -1) return -1;

        int right = height(root.right);
        if (right == -1) return -1;

        // Check if the height difference is greater than 1
        if (Math.abs(right - left) > 1) return -1;

        return 1 + Math.max(left, right);
    }

    public boolean isBalanced(TreeNode root) {
        if (root == null) return true;
        if (height(root) == -1) return false;
        return true;
    }
}
