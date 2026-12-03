
/*
Problem: Invert Binary Tree (LeetCode 226)
Description: Given the root of a binary tree, invert the tree and return its root. Inverting a binary tree means swapping the left and right children of every node.

Approach: Level Order Traversal (BFS) using Queue

Explanation:
1. If the root is null, return root.
2. Create a queue and insert the root node.
3. Traverse the tree using level order traversal.
4. Remove the front node from the queue.
5. Swap its left and right children using a temporary variable.
6. Add the non-null left and right children to the queue.
7. Repeat until the queue becomes empty.
8. Return the inverted tree.

Time Complexity: O(N)
Space Complexity: O(N)

N = Number of nodes in the binary tree
*/
package BinarySearchTrees;
import java.util.*;
public class InvertBinaryTree {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public TreeNode invertTree(TreeNode root) {
        if (root == null) return root;                       // Handle an empty tree

        // Create a queue for BFS traversal
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);                                         // Add the root node to the queue

        // Continue until all nodes are processed
        while (!q.isEmpty()) {
            int size = q.size();                              // Get the number of nodes at the current level

            for (int i = 0; i < size; i++) {
                TreeNode temp = q.poll();                     // Remove the front node from the queue

                // Swap the left and right children
                TreeNode curr = temp.left;
                temp.left = temp.right;
                temp.right = curr;

                if (temp.left != null) q.add(temp.left);       // Add the non-null left child to the queue

                if (temp.right != null) q.add(temp.right);     // Add the non-null right child to the queue
            }
        }
        return root;   // Return the root of the inverted tree
    }
}
