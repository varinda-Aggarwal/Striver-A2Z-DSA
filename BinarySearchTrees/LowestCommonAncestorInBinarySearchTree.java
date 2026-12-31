
/*
Problem: Lowest Common Ancestor of a Binary Search Tree (LeetCode 235) Given a Binary Search Tree and two nodes p and q, find their Lowest Common Ancestor (LCA).

Approach: Optimal - Using BST Properties

Explanation:
1. If root is null, return null.
2. If both p and q are smaller than root, search in the left subtree.
3. If both p and q are greater than root, search in the right subtree.
4. Otherwise, the current root is the LCA because p and q lie on different sides or one of them is the current root.

Time Complexity: O(H)
Space Complexity: O(H) for recursion stack.
*/

package BinarySearchTrees;
public class LowestCommonAncestorInBinarySearchTree {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        if (root == null) return null;

        if (p.val < root.val && q.val < root.val) {
            return lowestCommonAncestor(root.left, p, q);
        }

        if (p.val > root.val && q.val > root.val) {
            return lowestCommonAncestor(root.right, p, q);
        }

        return root;
    }
}
