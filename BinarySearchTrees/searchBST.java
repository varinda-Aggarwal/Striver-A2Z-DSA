/*
Problem: Search in a Binary Search Tree (LeetCode 700)
Description: Given the root of a binary search tree and an integer val, find the node whose value equals val and return the subtree rooted with that node. If the node does not exist, return null.

Approach: Recursive Binary Search

1. If the root is null, return null because the value is not present.
2. If root.val equals val, return the current root.
3. If val is greater than root.val, search in the right subtree.
4. Otherwise, search in the left subtree.

We use the BST property:
- All values in the left subtree are smaller than the root.
- All values in the right subtree are greater than the root.

This eliminates the unnecessary subtree at every step.

Time Complexity: O(H)
H is the height of the BST.
- Balanced BST: O(log N)
- Skewed BST: O(N)

Auxiliary Space: O(H)
Due to the recursive call stack.
*/
package BinarySearchTrees;
public class searchBST{
  // Definition of TreeNode
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }
    public TreeNode searchInBST(TreeNode root, int val) {
        if(root == null) return null;

        // Target value found
        if(root.val == val) return root;

        // Search in the right subtree
        else if(root.val < val) {
            return searchInBST(root.right, val);
        }

        // Search in the left subtree
        return searchInBST(root.left, val);
    }
}
