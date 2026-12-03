
/*
Problem: Minimum Depth of Binary Tree (LeetCode 111)
Description: Given the root of a binary tree, find its minimum depth. Minimum depth is the number of nodes along the shortest path from the root node to the nearest leaf node. A leaf node is a node that has no left or right child.

Example:
Input: root = [3,9,20,null,null,15,7]
Output: 2

Approach: Recursive DFS

Explanation:
1. If the current node is null, return 0.
2. If the left child is null, the minimum depth must be calculated through the right subtree.
3. If the right child is null, the minimum depth must be calculated through the left subtree.
4. If both children exist, calculate the minimum depth of both subtrees.
5. Add 1 to include the current node in the depth.

Time Complexity: O(n)
Space Complexity: O(h)

n = Number of nodes
h = Height of the tree (recursion stack)
*/

package BinarySearchTrees;
public class MinimumDepthOfBinaryTree{

     public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
    }

    public int minDepth(TreeNode root) {

        if (root == null) return 0;        // Base case: Empty node

        // If left subtree is absent, consider right subtree
        if (root.left == null) {
            return 1 + minDepth(root.right);
        }

        // If right subtree is absent, consider left subtree
        if (root.right == null) {
            return 1 + minDepth(root.left);
        }

        // If both subtrees exist, take the minimum depth
        return 1 + Math.min(minDepth(root.left), minDepth(root.right));
    }
}
