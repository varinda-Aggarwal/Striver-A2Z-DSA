
/*
Problem: Path Sum (LeetCode 112)
Description: Given the root of a binary tree and an integer targetSum, return true if the tree has a root-to-leaf path such that the sum of all node values along the path equals targetSum.
A leaf node is a node that has no left or right child.

Example:
Input: root = [5,4,8,11,null,13,4,7,2,null,null,null,1]
targetSum = 22

Output: true

Explanation:
The path 5 -> 4 -> 11 -> 2 has a sum of 22.

Approach: Recursive DFS (Current Sum)

Explanation:
1. Create a helper function that takes the current node, targetSum and current sum as parameters.
2. If the current node is null, return false.
3. Add the current node's value to the current sum.
4. Check if the current node is a leaf node.
5. If it is a leaf, check whether the current sum equals targetSum.
6. Otherwise, recursively explore the left and right subtrees with the updated sum.
7. If either subtree returns true, return true.

Time Complexity: O(n)
Space Complexity: O(h)

n = Number of nodes
h = Height of the tree (recursion stack)
*/

package BinarySearchTrees;
public class PathSum {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
    }

    public boolean helper(TreeNode root, int targetSum, int sum) {

        if (root == null) return false;       // Base case: Empty node

        sum += root.val;                     // Add current node value to the path sum

        // Check if current node is a leaf node
        if (root.left == null && root.right == null) {
            return sum == targetSum;
        }

        // Explore left and right subtrees
        return helper(root.left, targetSum, sum) || helper(root.right, targetSum, sum);
    }

    public boolean hasPathSum(TreeNode root, int targetSum) {
        // Empty tree cannot have a root-to-leaf path
        if (root == null) return false;

        return helper(root, targetSum, 0);
    }
}
