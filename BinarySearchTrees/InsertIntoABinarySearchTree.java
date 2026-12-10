
/*
Problem: Insert into a Binary Search Tree (LeetCode 701)

Description: Given the root of a BST and a value, insert the new value into the BST and return the updated root.

Approach: Recursive BST Insertion

1. If root is null, create a new node with the given value and return it. This is the insertion position.
2. If the given value is smaller than root.val, recursively insert it into the left subtree.
3. If the given value is greater than root.val, recursively insert it into the right subtree.
4. Assign the returned node to root.left or root.right to connect the newly inserted node with its parent.
5. Return the root after insertion.

We use the BST property to decide the direction of traversal.

Time Complexity: O(H)
H is the height of the BST.
- Balanced BST: O(log N)
- Skewed BST: O(N)

Auxiliary Space: O(H)
Due to the recursive call stack.
*/
package BinarySearchTrees;
public class InsertIntoABinarySearchTree {

    // Definition of TreeNode
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public TreeNode insertIntoBST(TreeNode root, int val) {
        // Create a new node at the empty position
        if(root == null) return new TreeNode(val);

        // Insert into the right subtree
        if(root.val < val) {
            root.right = insertIntoBST(root.right, val);
        }
        // Insert into the left subtree
        else {
            root.left = insertIntoBST(root.left, val);
        }
        return root;
    }
}
