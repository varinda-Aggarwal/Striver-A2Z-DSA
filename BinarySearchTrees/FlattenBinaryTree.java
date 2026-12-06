
/*
Problem: Flatten Binary Tree to Linked List (LeetCode 114)

Description: Given the root of a binary tree, flatten the tree into a linked list. The linked list should follow the preorder traversal order. The left pointer of every node must be null, and the right pointer should point to the next node.

--------------------------------------------------

Approach 1: Preorder Traversal (Root -> Left -> Right)

Explanation:
1. Store the original right subtree in a temporary node.
2. Move the left subtree to the right side.
3. Make the left pointer null.
4. Recursively flatten the shifted left subtree.
5. Use a global curr pointer to track the last node of the flattened linked list.
6. Attach the original right subtree to curr.
7. Move curr to the next node and recursively flatten the original right subtree.

Time Complexity: O(N)
Space Complexity: O(H) for the recursion stack.

--------------------------------------------------

Approach 2: Reverse Preorder Traversal (Optimal)

Explanation:
1. Traverse the right subtree first.
2. Traverse the left subtree next.
3. Attach the current node to the previously processed node using curr.
4. Make the left pointer null.
5. Update curr to the current node.
The traversal order is Right -> Left -> Root. This reverse preorder traversal constructs the required preorder linked list without searching for the last node.

Time Complexity: O(N)
Space Complexity: O(H) for the recursion stack.
*/

package BinarySearchTrees;
public class FlattenBinaryTree {

    // Definition of TreeNode
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // Approach 1: Preorder Traversal
    TreeNode curr = null;

    public void flattenBruteForce(TreeNode root) {
        if(root == null) return;
        TreeNode temp = root.right;         // Store the original right subtree

        root.right = root.left;             // Move the left subtree to the right
        root.left = null;                   // Make the left pointer null

        flattenBruteForce(root.right);      // Flatten the shifted left subtree

        if(temp == null) return;            // If original right subtree is null, return

        curr.right = temp;                  // Attach original right subtree
        curr = curr.right;                  // Move curr to the next node

        flattenBruteForce(temp);            // Flatten original right subtree
    }


    // Approach 2: Reverse Preorder (Optimal)
    TreeNode prev = null;

    public void flattenOptimal(TreeNode root) {
        if(root == null) return;
        flattenOptimal(root.right);        // Flatten right subtree first
        flattenOptimal(root.left);         // Flatten left subtree

        root.right = prev;                 // Attach previously processed nodes
        root.left = null;                  // Make left pointer null

        prev = root;                       // Update prev to current node
    }
}
