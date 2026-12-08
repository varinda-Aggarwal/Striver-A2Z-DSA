/*
Problem: Cousins in Binary Tree (LeetCode 993)
Description: Given the root of a binary tree and the values of two different nodes x and y, return true if the nodes corresponding to x and y are cousins, otherwise false.

Two nodes are cousins if:
1. They have the same depth.
2. They have different parents.

Approach: BFS (Level Order Traversal)

Explanation:
1. Use a Queue to perform level order traversal.
2. Process all nodes at the current level using the queue size.
3. Maintain two boolean variables:
   - found1: checks whether node x exists at the current level.
   - found2: checks whether node y exists at the current level.
4. For every node, check whether its left and right children are x and y (in either order). If yes, they are siblings, so return false.
5. Add the left and right children to the queue.
6. After processing the entire level:
   - If both found1 and found2 are true, return true.
   - Otherwise, continue to the next level.
7. If no cousins are found, return false.

Time Complexity: O(N)
Space Complexity: O(N) - Queue
*/

package BinarySearchTrees;
import java.util.*;
class CousinsInBinaryTree {

     // Definition of TreeNode
    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }
    
    public boolean isCousins(TreeNode root, int x, int y) {
        if(root == null) return false;

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty()) {
            int size = q.size();
            boolean found1 = false;
            boolean found2 = false;
            for(int i = 0; i < size; i++) {
                TreeNode curr = q.poll();

                // Check whether x and y are siblings
                if(curr.left != null && curr.right != null) {
                    if((curr.left.val == x && curr.right.val == y) ||
                       (curr.left.val == y && curr.right.val == x)) {
                        return false;
                    }
                }

                if(curr.val == x) found1 = true;
                if(curr.val == y) found2 = true;
                if(curr.left != null) q.add(curr.left);
                if(curr.right != null) q.add(curr.right);
            }

            // Both nodes are at the same level and are not siblings
            if(found1 && found2) return true;
        }
        return false;
    }
}
