
/*
Problem: Binary Tree Level Order Traversal (LeetCode 102)
Approach: BFS using Queue

Explanation:
1. Create a queue and insert the root node.
2. Traverse the tree level by level.
3. Store the current queue size to identify the number of nodes at the current level.
4. Process exactly those nodes.
5. Add their left and right children to the queue.
6. Store each level in a separate ArrayList.

Time Complexity: O(N)
Space Complexity: O(N)

*/

package BinarySearchTrees;
import java.util.*;
public class LevelOrderTraversal {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
    }
    
    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();

        if(root == null) return ans;
        q.add(root);

        while(!q.isEmpty()) {
            int size = q.size();
            List<Integer> temp = new ArrayList<>();

            for(int i = 0; i < size; i++) {
                TreeNode curr = q.poll();
                temp.add(curr.val);

                if(curr.left != null) {
                    q.add(curr.left);
                }

                if(curr.right != null) {
                    q.add(curr.right);
                }
            }
            ans.add(temp);
        }
        return ans;
    }
}
