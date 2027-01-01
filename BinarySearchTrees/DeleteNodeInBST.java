/*
Problem: Delete Node in a BST (LeetCode 450)

Given the root of a Binary Search Tree and a key, delete the node with the given key and return the updated BST.

Approach: Optimal - Recursive BST Deletion

Explanation:
1. If root is null, return null.
2. Search for the node using BST properties:
   - If key is smaller, search in the left subtree.
   - If key is greater, search in the right subtree.
3. Once the node is found:
   - Case 1: If left child is null, return right child.
   - Case 2: If right child is null, return left child.
   - Case 3: If both children exist:
     - Find the inorder successor (smallest node in right subtree).
     - Replace the current node's value with successor's value.
     - Delete the successor from the right subtree.
4. Return the updated root.

Time Complexity: O(H)
Space Complexity: O(H) for recursion stack.
*/

package BinarySearchTrees;
public class DeleteNodeInBST {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) return null;

        // Find the node to be deleted
        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        }
        else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        }
        else {
            // Case 1: No left child
            if (root.left == null) return root.right;

            // Case 2: No right child
            if (root.right == null) return root.left;

            // Case 3: Both children exist
            TreeNode curr = root.right;

            // Find inorder successor
            while (curr.left != null) {
                curr = curr.left;
            }

            root.val = curr.val;
            root.right = deleteNode(root.right, curr.val);
        }

        return root;
    }
}
