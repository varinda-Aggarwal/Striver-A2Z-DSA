
/*
Problem: Diameter of Binary Tree

Description: Given the root of a binary tree, find the diameter of the tree. Diameter is the length of the longest path between any two nodes. Here, diameter is calculated as the number of edges.

Example:
Input:
        1
       / \
      2   3

Output: 2

Approach: Optimized DFS (Height + Diameter)

Explanation:
1. Calculate the height of the left and right subtrees.
2. Diameter passing through the current node is: leftHeight + rightHeight
3. Update the maximum diameter at every node.
4. Return the height of the current subtree: 1 + max(leftHeight, rightHeight)
5. Calculate height and diameter together in a single traversal.

Time Complexity: O(n)
Space Complexity: O(h)

h = Height of the tree (recursion stack)
*/

package BinarySearchTrees;
public class DiameterOfBinaryTree{

      public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
    }

    int diameter = 0;

    public int height(TreeNode root) {
        if (root == null) return 0;
        int left = height(root.left);
        int right = height(root.right);

        int curr = left + right;

        diameter = Math.max(curr, diameter);
        return 1 + Math.max(left, right);
    }

    public int diameter(TreeNode root) {
        diameter = 0;
        if (root == null) return 0;
        height(root);
        return diameter;
    }
}
