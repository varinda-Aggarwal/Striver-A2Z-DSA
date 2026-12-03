
/*
Problem: Binary Tree Zigzag Level Order Traversal (LeetCode 103)
Description: Given the root of a binary tree, return the zigzag level order traversal of its nodes' values. The first level is traversed from left to right, the second from right to left, and so on.

Approach: BFS + Queue + Collections.reverse()

Explanation:
1. Create a queue to perform level order traversal.
2. Insert the root node into the queue.
3. Maintain a level variable to identify the current level.
4. Process all nodes belonging to the current level.
5. Store their values in a temporary list.
6. If the current level is even, reverse the temporary list.
7. Add the temporary list to the answer.
8. Increment the level and repeat until the queue becomes empty.

Time Complexity: O(N)
Space Complexity: O(N)

N = Number of nodes in the binary tree
*/

package BinarySearchTrees;
import java.util.*;
public class ZigZagLevelOrderTraversal {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();        // Queue for level order traversal

        List<List<Integer>> ans = new ArrayList<>();    // Store the final zigzag traversal

        if (root == null) return ans;    // Handle an empty tree

        q.add(root);                      // Add the root node to the queue

        // Maintain the current level
        int level = 1;

        while (!q.isEmpty()) {
            List<Integer> temp = new ArrayList<>();       // Store values of the current level
            int size = q.size();                    // Get the number of nodes at the current level
 
            for (int i = 0; i < size; i++) {
                TreeNode curr = q.poll();                  // Remove the front node from the queue

                temp.add(curr.val);                        // Add the current node's value

                if (curr.left != null) q.add(curr.left);   // Add the left child to the queue

                if (curr.right != null) q.add(curr.right);  // Add the right child to the queue
            }

            // Reverse the values at even-numbered levels
            if (level % 2 == 0) {
                Collections.reverse(temp);
            }

            ans.add(temp);       // Add the current level to the answer
            level++;             // Move to the next level
        }
        return ans;
    }
}
