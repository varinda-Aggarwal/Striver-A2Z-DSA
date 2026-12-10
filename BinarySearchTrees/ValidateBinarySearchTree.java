/*
Problem: Validate Binary Search Tree (LeetCode 98)
Description: Given the root of a binary tree, determine whether it is a valid Binary Search Tree (BST).

A valid BST satisfies:
1. Every node in the left subtree has a value smaller than the current node.
2. Every node in the right subtree has a value greater than the current node.
3. Both left and right subtrees must also be valid BSTs.

Approach: Recursion with Range Validation

1. Initially, pass the minimum and maximum possible values using Long.MIN_VALUE and Long.MAX_VALUE.
2. If the current node is null, return true.
3. Check whether the current node's value lies strictly between the given minimum and maximum.
4. For the left subtree:
   - Keep the minimum unchanged.
   - Update the maximum to root.val.
5. For the right subtree:
   - Update the minimum to root.val.
   - Keep the maximum unchanged.
6. If both subtrees are valid, return true.
We use long instead of int to handle Integer.MIN_VALUE and Integer.MAX_VALUE correctly.

Time Complexity: O(N) Each node is visited exactly once.
Auxiliary Space: O(H) Due to the recursive call stack, where H is the height of the tree.
*/
package BinarySearchTrees;
public class ValidateBinarySearchTree {

    // Definition of TreeNode
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // Validate each node within its allowed range
    public boolean check(TreeNode root, long min, long max) {
        if(root == null) return true;

        // Check whether the current node violates the BST property
        if(root.val <= min || root.val >= max) return false;

        // Validate left and right subtrees with updated ranges
        return check(root.left, min, root.val) && check(root.right, root.val, max);
    }

    public boolean isValidBST(TreeNode root) {
        if(root == null) return true;
        return check(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
}
