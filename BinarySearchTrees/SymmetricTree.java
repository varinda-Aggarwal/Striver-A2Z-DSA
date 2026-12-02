
/*
Problem: Symmetric Tree (LeetCode 101)
Description: Given the root of a binary tree, check whether the tree is symmetric around its center (mirror image of itself).

Example:
Input: root = [1,2,2,3,4,4,3]
Output: true

Approach: Recursive DFS (Mirror Comparison)

Explanation:
1. If both nodes are null, they are mirror images. Return true.
2. If one node is null and the other is not, their structures are different. Return false.
3. If the values of both nodes are different, return false.
4. Recursively compare:
   - Left subtree of the first node with the right subtree of the second node.
   - Right subtree of the first node with the left subtree of the second node.
5. Both recursive comparisons must return true for the tree to be symmetric.

Time Complexity: O(n)
Space Complexity: O(h)

n = Number of nodes in the tree
h = Height of the tree (recursion stack)
*/

package BinarySearchTrees;

public class SymmetricTree{

     public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
    }

    public boolean isMirror(TreeNode left, TreeNode right) {
        if (left == null && right == null) return true;        // Both nodes are null

        if (left == null || right == null) return false;       // One node is null and the other is not

        if (left.val != right.val) return false;               // Check whether corresponding node values are equal

        // Compare the subtrees in mirror order
        return isMirror(left.left, right.right) && isMirror(left.right, right.left);
    }

    public boolean isSymmetric(TreeNode root) {
        if (root == null) return true;             // An empty tree is symmetric

        return isMirror(root.left, root.right);    // Compare left and right subtrees as mirror images
    }
}
