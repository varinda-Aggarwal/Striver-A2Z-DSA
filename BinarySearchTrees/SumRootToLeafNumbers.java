
package BinarySearchTrees;

/*
Problem: Sum Root to Leaf Numbers (LeetCode 129)

Description: Given the root of a binary tree containing digits from 0 to 9, each root-to-leaf path represents a number. Return the sum of all root-to-leaf numbers.

Approach: DFS + Recursion

Explanation:
1. Use DFS to traverse every root-to-leaf path.
2. Maintain a variable 'value' to construct the number.
3. For every node, update value using: value = value * 10 + root.val
4. If the current node is a leaf, return the constructed number.
5. Otherwise, recursively calculate the sum of the left and right subtrees.
6. Return the sum of both recursive calls.

Time Complexity: O(N)
Space Complexity: O(H) - Recursion Stack
*/

public class SumRootToLeafNumbers {

    // Definition of TreeNode
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public int helper(TreeNode root, int value) {
        if(root == null) return 0;
        value = value * 10 + root.val;
        if(root.left == null && root.right == null) return value;
        return helper(root.left, value) + helper(root.right, value);
    }

    public int sumNumbers(TreeNode root) {
        return helper(root, 0);
    }
}
