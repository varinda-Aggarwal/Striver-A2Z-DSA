/*
Problem: Populating Next Right Pointers in Each Node (LeetCode 116)
Description: Given a perfect binary tree, populate each node's next pointer to point to its next right node. If there is no next right node, set next to null.

Approach 1: BFS (Level Order Traversal) Using Queue

Explanation:
1. Use a Queue to perform level order traversal.
2. Process all nodes at the current level using the queue size.
3. For every node:
   - If it is the last node of the level, set next to null.
   - Otherwise, connect it to the front node of the queue.
4. Add the left and right children to the queue.
5. Return the original root.

Time Complexity: O(N)
Space Complexity: O(N) - Queue


Approach 2: Recursive DFS Using Next Pointers

Explanation:
1. If root is null or it is a leaf node, return root.
2. Connect the left child to the right child: root.left.next = root.right
3. Recursively process the left subtree.
4. If root.next exists, connect the right child to the left child of the next parent: root.right.next = root.next.left
5. Recursively process the right subtree.
6. Return the original root.

Time Complexity: O(N)
Space Complexity: O(H) - Recursion Stack

Note: The recursive stack is allowed by the problem's follow-up. Auxiliary space excluding recursion stack: O(1).

*/

package BinarySearchTrees;
import java.util.*;
public class PopulatingNextRightPointers {

     // Definition of TreeNode
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode next;
        TreeNode(int val) {
            this.val = val;
        }
    }

    public TreeNode connect(TreeNode root) {
        if(root == null) return null;

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()) {
            int size = q.size();

            for(int i = 0; i < size; i++) {
                TreeNode curr = q.poll();

                // Connect the current node to the next node at the same level
                if(i == size - 1) {
                    curr.next = null;
                } else {
                    curr.next = q.peek();
                }

                if(curr.left != null) q.add(curr.left);
                if(curr.right != null) q.add(curr.right);
            }
        }

        return root;
    }


    public TreeNode connectRecursive(TreeNode root) {
        if(root == null) return null;

        if(root.left == null && root.right == null) {
            return root;
        }

        // Connect siblings
        root.left.next = root.right;

        // Process the left subtree first
        connectRecursive(root.left);

        // Connect cousins
        if(root.next != null) {
            root.right.next = root.next.left;
        }

        // Process the right subtree
        connectRecursive(root.right);

        return root;
    }
}