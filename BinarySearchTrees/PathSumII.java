
 /*
Problem: Path Sum II (LeetCode 113)

Description: Given the root of a binary tree and an integer targetSum, return all root-to-leaf paths where the sum of the node values in each path equals targetSum.

Approach: Recursive DFS + Backtracking

Explanation:
1. Maintain a path list to store the current root-to-leaf path.
2. Maintain an ans list to store all valid paths.
3. Traverse the tree recursively and keep updating the current sum.
4. Whenever a leaf node is reached, check whether the current sum equals targetSum.
5. If the sum matches, add a copy of the current path to ans.
6. Explore both left and right subtrees recursively.
7. After exploring both subtrees, remove the current node from path to backtrack.

Time Complexity: O(N + K * H)
Space Complexity: O(H) auxiliary space, excluding output.

N = Number of nodes
K = Number of valid paths
H = Height of the binary tree
*/

package BinarySearchTrees;
import java.util.*;
public class PathSumII {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
    }

    public void helper(TreeNode root, int targetSum, int sum, List<Integer> path, List<List<Integer>> ans) {
        if (root == null) return;       // Base case: If the current node is null, return

        // Check whether the current node is a leaf and its path sum matches targetSum
        if (root.left == null && root.right == null && sum + root.val == targetSum) {

            path.add(root.val);               // Add the leaf node to the current path
            ans.add(new ArrayList<>(path));   // Store a copy of the valid path in the answer list

            path.remove(path.size() - 1);     // Remove the leaf node to backtrack
            return;
        }

        path.add(root.val);       // Add the current node to the path

        helper(root.left, targetSum, sum + root.val, path, ans);    // Explore the left subtree and update the current sum

        helper(root.right, targetSum, sum + root.val, path, ans);   // Explore the right subtree and update the current sum

        path.remove(path.size() - 1);      // Remove the current node after exploring both subtrees
    }

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();   // Store all valid root-to-leaf paths

        List<Integer> path = new ArrayList<>();        // Maintain the current root-to-leaf path

        if (root == null) return ans;                  // Handle an empty tree

        helper(root, targetSum, 0, path, ans);    // Start DFS traversal with an initial sum of 0
        return ans;
    }
}
